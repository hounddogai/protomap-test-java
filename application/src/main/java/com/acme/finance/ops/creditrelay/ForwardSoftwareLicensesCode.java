package com.acme.finance.ops.creditrelay;

import com.acme.compliance.v1.GetSanctionApprovalStatusRequest;
import com.acme.compliance.v1.SanctionApprovalServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.helpdesk.v1.EstimateTicketRequest;
import com.acme.helpdesk.v1.Ticket;
import com.acme.helpdesk.v1.TicketCalculationServiceGrpc;
import com.acme.licensing.v1.RecalculateSoftwareLicensesRequest;
import com.acme.licensing.v1.SoftwareLicenseCalculationServiceGrpc;
import com.acme.procurement.v1.PurchaseOrder;
import com.acme.procurement.v1.PurchaseOrderWorkflowServiceGrpc;
import com.acme.procurement.v1.RetryPurchaseOrderWorkflowRequest;
import java.util.Map;

/** Reads acme.licensing.v1.SoftwareLicenseCalculationService/RecalculateSoftwareLicenses and hands what it keeps to the destination of its kind. */
final class ForwardSoftwareLicensesCode {
    private ForwardSoftwareLicensesCode() {}

    /** What the job keeps of each RecalculateSoftwareLicenses response. */
    record Extract(String currencyCode, String status, String softwareLicenseCurrencyCode, String correlationId) {}

    /** Where the job hands each item. */
    interface Destination {
        void send(Extract item);
    }

    /** Hands items to acme.procurement.v1.PurchaseOrderWorkflowService. */
    static final class PurchaseOrderWorkflowDestination implements Destination {
        private final PurchaseOrderWorkflowServiceGrpc.PurchaseOrderWorkflowServiceBlockingStub stub;

        PurchaseOrderWorkflowDestination(ChannelRegistry channels) {
            this.stub = PurchaseOrderWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderWorkflowService"));
        }

        @Override
        public void send(Extract item) {
            stub.retryPurchaseOrderWorkflow(RetryPurchaseOrderWorkflowRequest.newBuilder()
                    .setPurchaseOrder(PurchaseOrder.newBuilder().setNotes(item.status()).setPurchaseOrderId(item.correlationId()))
                    .build());
        }
    }

    /** Sends items to acme.helpdesk.v1.TicketCalculationService. */
    static final class TicketCalculationDestination implements Destination {
        private final TicketCalculationServiceGrpc.TicketCalculationServiceBlockingStub stub;

        TicketCalculationDestination(ChannelRegistry channels) {
            this.stub = TicketCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.helpdesk.v1.TicketCalculationService"));
        }

        @Override
        public void send(Extract item) {
            stub.estimateTicket(EstimateTicketRequest.newBuilder()
                    .setTicket(Ticket.newBuilder().setTicketId(item.status()).setSubject(item.correlationId()))
                    .setTicketId(item.currencyCode())
                    .build());
        }
    }

    /** Hands items to acme.compliance.v1.SanctionApprovalService. */
    static final class SanctionApprovalDestination implements Destination {
        private final SanctionApprovalServiceGrpc.SanctionApprovalServiceBlockingStub stub;

        SanctionApprovalDestination(ChannelRegistry channels) {
            this.stub = SanctionApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionApprovalService"));
        }

        @Override
        public void send(Extract item) {
            stub.getSanctionApprovalStatus(GetSanctionApprovalStatusRequest.newBuilder()
                    .setSanctionId(item.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = SoftwareLicenseCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.licensing.v1.SoftwareLicenseCalculationService"));
        var response = origin.recalculateSoftwareLicenses(RecalculateSoftwareLicensesRequest.newBuilder().setSoftwareLicenseId("nightly-forward-software-licenses-code").build());
        Extract item = new Extract(
                response.getBreakdown().getCurrencyCode(),
                Text.normalize(response.getResult().getStatus()),
                Text.normalize(response.getSoftwareLicense().getCurrencyCode()),
                response.getResult().getCorrelationId());
        routeForwardSoftwareLicensesCode("sanction-approval", item, Map.of(
                "purchase-order-workflow", new PurchaseOrderWorkflowDestination(channels),
                "ticket-calculation", new TicketCalculationDestination(channels),
                "sanction-approval", new SanctionApprovalDestination(channels)));
    }

    /** Hands an item to the destination registered for its kind. */
    static void routeForwardSoftwareLicensesCode(String kind, Extract item, Map<String, Destination> registry) {
        Destination destination = registry.get(kind);
        if (destination == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        destination.send(item);
    }
}
