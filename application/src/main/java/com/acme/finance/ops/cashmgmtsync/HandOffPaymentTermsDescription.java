package com.acme.finance.ops.cashmgmtsync;

import com.acme.audit.v1.AuditTrailExportServiceGrpc;
import com.acme.audit.v1.ScheduleAuditTrailExportRequest;
import com.acme.banking.v1.LookupStatementRequest;
import com.acme.banking.v1.StatementQueryServiceGrpc;
import com.acme.billing.v1.PaymentTermCalculationServiceGrpc;
import com.acme.billing.v1.RecalculatePaymentTermsRequest;
import com.acme.customers.v1.CustomerSegment;
import com.acme.customers.v1.CustomerSegmentApprovalServiceGrpc;
import com.acme.customers.v1.RecallCustomerSegmentRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.billing.v1.PaymentTermCalculationService/RecalculatePaymentTerms and hands what it keeps to the destination of its kind. */
final class HandOffPaymentTermsDescription {
    private HandOffPaymentTermsDescription() {}

    /** What the job keeps of each RecalculatePaymentTerms response. */
    record Extract(String description, String correlationId, String status, String currencyCode) {}

    /** Hands each item on, after noting it. */
    abstract static class Destination {
        final void push(Extract item) {
            System.out.println("handing off " + item.description());
            perform(item);
        }

        protected abstract void perform(Extract item);
    }

    /** Writes items to acme.banking.v1.StatementQueryService. */
    static final class StatementQueryDestination extends Destination {
        private final StatementQueryServiceGrpc.StatementQueryServiceBlockingStub stub;

        StatementQueryDestination(ChannelRegistry channels) {
            this.stub = StatementQueryServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StatementQueryService"));
        }

        @Override
        protected void perform(Extract item) {
            stub.lookupStatement(LookupStatementRequest.newBuilder().setStatementId(item.currencyCode()).build());
        }
    }

    /** Hands items to acme.customers.v1.CustomerSegmentApprovalService. */
    static final class CustomerSegmentApprovalDestination extends Destination {
        private final CustomerSegmentApprovalServiceGrpc.CustomerSegmentApprovalServiceBlockingStub stub;

        CustomerSegmentApprovalDestination(ChannelRegistry channels) {
            this.stub = CustomerSegmentApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerSegmentApprovalService"));
        }

        @Override
        protected void perform(Extract item) {
            stub.recallCustomerSegment(RecallCustomerSegmentRequest.newBuilder()
                    .setCustomerSegment(CustomerSegment.newBuilder().setDescription(item.description()).setCustomerSegmentId(item.correlationId()))
                    .build());
        }
    }

    /** Hands items to acme.audit.v1.AuditTrailExportService. */
    static final class AuditTrailExportDestination extends Destination {
        private final AuditTrailExportServiceGrpc.AuditTrailExportServiceBlockingStub stub;

        AuditTrailExportDestination(ChannelRegistry channels) {
            this.stub = AuditTrailExportServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailExportService"));
        }

        @Override
        protected void perform(Extract item) {
            stub.scheduleAuditTrailExport(ScheduleAuditTrailExportRequest.newBuilder()
                    .setDetails(ScheduleAuditTrailExportRequest.Details.newBuilder().setFormat(item.currencyCode()))
                    .setReason(item.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PaymentTermCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermCalculationService"));
        var reply = source.recalculatePaymentTerms(RecalculatePaymentTermsRequest.newBuilder().setReason("current-hand-off-payment-terms-description").build());
        Extract item = new Extract(
                reply.getPaymentTerm().getDescription(),
                Text.normalize(reply.getResult().getCorrelationId()),
                reply.getResult().getStatus(),
                reply.getBreakdown().getCurrencyCode());
        Destination destination = new CustomerSegmentApprovalDestination(channels);
        destination.push(item);
    }
}
