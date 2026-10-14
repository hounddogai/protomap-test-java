package com.acme.finance.ops.taxopssweeper;

import com.acme.compliance.v1.ComplianceCaseCalculationServiceGrpc;
import com.acme.compliance.v1.QuoteComplianceCaseRequest;
import com.acme.customers.v1.CustomerApprovalServiceGrpc;
import com.acme.customers.v1.SubmitCustomerRequest;
import com.acme.edgegateway.v1.ListRouteBindingsRequest;
import com.acme.edgegateway.v1.RouteBindingServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CloseChecklistNotificationServiceGrpc;
import com.acme.financeportal.v1.SendCloseChecklistTestNoticeRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.financeportal.v1.CloseChecklistNotificationService/SendCloseChecklistTestNotice and hands what it keeps to the handoff of its kind. */
final class ExportCloseChecklistTestNoticeStatus {
    private ExportCloseChecklistTestNoticeStatus() {}

    /** What the job keeps of each SendCloseChecklistTestNotice response. */
    record Entry(String status, String correlationId) {}

    /** Where the job hands each row. */
    interface Handoff {
        void send(Entry row);
    }

    /** Writes rows to acme.compliance.v1.ComplianceCaseCalculationService. */
    static final class ComplianceCaseCalculationHandoff implements Handoff {
        private final ComplianceCaseCalculationServiceGrpc.ComplianceCaseCalculationServiceBlockingStub stub;

        ComplianceCaseCalculationHandoff(ChannelRegistry channels) {
            this.stub = ComplianceCaseCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseCalculationService"));
        }

        @Override
        public void send(Entry row) {
            stub.quoteComplianceCase(QuoteComplianceCaseRequest.newBuilder()
                    .setDetails(QuoteComplianceCaseRequest.Details.newBuilder().setCurrencyCode(row.status()))
                    .build());
        }
    }

    /** Writes rows to acme.customers.v1.CustomerApprovalService. */
    static final class CustomerApprovalHandoff implements Handoff {
        private final CustomerApprovalServiceGrpc.CustomerApprovalServiceBlockingStub stub;

        CustomerApprovalHandoff(ChannelRegistry channels) {
            this.stub = CustomerApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerApprovalService"));
        }

        @Override
        public void send(Entry row) {
            stub.submitCustomer(SubmitCustomerRequest.newBuilder()
                    .setDetails(SubmitCustomerRequest.Details.newBuilder().setComment(row.status()))
                    .build());
        }
    }

    /** Passes rows to acme.edgegateway.v1.RouteBindingService. */
    static final class RouteBindingHandoff implements Handoff {
        private final RouteBindingServiceGrpc.RouteBindingServiceBlockingStub stub;

        RouteBindingHandoff(ChannelRegistry channels) {
            this.stub = RouteBindingServiceGrpc.newBlockingStub(channels.lookup("acme.edgegateway.v1.RouteBindingService"));
        }

        @Override
        public void send(Entry row) {
            stub.listRouteBindings(ListRouteBindingsRequest.newBuilder()
                    .setFilter(ListRouteBindingsRequest.Filter.newBuilder().setOwnerId(row.correlationId()).setRegion(row.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = CloseChecklistNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.CloseChecklistNotificationService"));
        var got = origin.sendCloseChecklistTestNotice(SendCloseChecklistTestNoticeRequest.newBuilder().setReason("main-export-close-checklist-test-notice-status").build());
        Entry row = new Entry(got.getOutcome().getStatus(), got.getResult().getCorrelationId());
        Map<String, Supplier<Handoff>> factories = Map.of(
                "compliance-case-calculation", () -> new ComplianceCaseCalculationHandoff(channels),
                "customer-approval", () -> new CustomerApprovalHandoff(channels),
                "route-binding", () -> new RouteBindingHandoff(channels));
        factories.get("route-binding").get().send(row);
    }
}
