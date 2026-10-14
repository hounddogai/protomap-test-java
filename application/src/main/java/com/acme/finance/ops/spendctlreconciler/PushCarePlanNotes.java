package com.acme.finance.ops.spendctlreconciler;

import com.acme.careplans.v1.CarePlanServiceGrpc;
import com.acme.careplans.v1.CloneCarePlanRequest;
import com.acme.edgegateway.v1.CloneRouteBindingRequest;
import com.acme.edgegateway.v1.RouteBinding;
import com.acme.edgegateway.v1.RouteBindingServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceTemplate;
import com.acme.invoicing.v1.InvoiceTemplateApprovalServiceGrpc;
import com.acme.invoicing.v1.RecallInvoiceTemplateRequest;
import com.acme.treasury.v1.BankTransferQueryServiceGrpc;
import com.acme.treasury.v1.FindBankTransfersRequest;
import java.util.Map;

/** Reads acme.careplans.v1.CarePlanService/CloneCarePlan and hands what it keeps to the destination of its kind. */
final class PushCarePlanNotes {
    private PushCarePlanNotes() {}

    /** What the job keeps of each CloneCarePlan response. */
    record Entry(String notes, String message, String number) {}

    /** Where the job hands each row. */
    interface Destination {
        void send(Entry row);
    }

    /** Sends rows to acme.invoicing.v1.InvoiceTemplateApprovalService. */
    static final class InvoiceTemplateApprovalDestination implements Destination {
        private final InvoiceTemplateApprovalServiceGrpc.InvoiceTemplateApprovalServiceBlockingStub stub;

        InvoiceTemplateApprovalDestination(ChannelRegistry channels) {
            this.stub = InvoiceTemplateApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateApprovalService"));
        }

        @Override
        public void send(Entry row) {
            stub.recallInvoiceTemplate(RecallInvoiceTemplateRequest.newBuilder()
                    .setInvoiceTemplate(InvoiceTemplate.newBuilder().setNumber(row.number()))
                    .build());
        }
    }

    /** Passes rows to acme.treasury.v1.BankTransferQueryService. */
    static final class BankTransferQueryDestination implements Destination {
        private final BankTransferQueryServiceGrpc.BankTransferQueryServiceBlockingStub stub;

        BankTransferQueryDestination(ChannelRegistry channels) {
            this.stub = BankTransferQueryServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferQueryService"));
        }

        @Override
        public void send(Entry row) {
            stub.findBankTransfers(FindBankTransfersRequest.newBuilder()
                    .setOrderBy(row.notes())
                    .setFilter(FindBankTransfersRequest.Filter.newBuilder().setOwnerId(row.message()))
                    .build());
        }
    }

    /** Passes rows to acme.edgegateway.v1.RouteBindingService. */
    static final class RouteBindingDestination implements Destination {
        private final RouteBindingServiceGrpc.RouteBindingServiceBlockingStub stub;

        RouteBindingDestination(ChannelRegistry channels) {
            this.stub = RouteBindingServiceGrpc.newBlockingStub(channels.lookup("acme.edgegateway.v1.RouteBindingService"));
        }

        @Override
        public void send(Entry row) {
            stub.cloneRouteBinding(CloneRouteBindingRequest.newBuilder()
                    .setRouteBinding(RouteBinding.newBuilder().setRouteBindingId(row.message()).setName(row.notes()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = CarePlanServiceGrpc.newBlockingStub(channels.lookup("acme.careplans.v1.CarePlanService"));
        var response = upstream.cloneCarePlan(CloneCarePlanRequest.newBuilder().setRequestId("live-push-care-plan-notes").build());
        Entry row = new Entry(
                response.getCarePlan().getNotes(),
                Text.normalize(response.getResult().getMessage()),
                response.getCarePlan().getNumber());
        Map<String, Destination> registry = Map.of(
                "invoice-template-approval", new InvoiceTemplateApprovalDestination(channels),
                "bank-transfer-query", new BankTransferQueryDestination(channels),
                "route-binding", new RouteBindingDestination(channels));
        registry.get("invoice-template-approval").send(row);
    }
}
