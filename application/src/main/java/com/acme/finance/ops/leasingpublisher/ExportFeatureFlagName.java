package com.acme.finance.ops.leasingpublisher;

import com.acme.banking.v1.Mandate;
import com.acme.banking.v1.MandateValidationServiceGrpc;
import com.acme.banking.v1.PreviewMandateRequest;
import com.acme.billing.v1.Invoice;
import com.acme.billing.v1.InvoiceApprovalServiceGrpc;
import com.acme.billing.v1.RecallInvoiceRequest;
import com.acme.collections.v1.StartWriteOffWorkflowRequest;
import com.acme.collections.v1.WriteOff;
import com.acme.collections.v1.WriteOffWorkflowServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.featureflags.v1.FeatureFlagQueryServiceGrpc;
import com.acme.featureflags.v1.LookupFeatureFlagRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ticketing.v1.CountTicketsRequest;
import com.acme.ticketing.v1.TicketQueryServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.featureflags.v1.FeatureFlagQueryService/LookupFeatureFlag and hands what it keeps to the sink of its kind. */
final class ExportFeatureFlagName {
    private ExportFeatureFlagName() {}

    /** What the job keeps of each LookupFeatureFlag response. */
    record Entry(String name, String description, String correlationId, String status) {}

    /** Where the job hands each row. */
    interface Sink {
        void apply(Entry row);
    }

    /** Passes rows to acme.banking.v1.MandateValidationService. */
    static final class MandateValidationSink implements Sink {
        private final MandateValidationServiceGrpc.MandateValidationServiceBlockingStub stub;

        MandateValidationSink(ChannelRegistry channels) {
            this.stub = MandateValidationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateValidationService"));
        }

        @Override
        public void apply(Entry row) {
            stub.previewMandate(PreviewMandateRequest.newBuilder()
                    .setMandate(Mandate.newBuilder().setNotes(row.status()))
                    .setReason(row.name())
                    .setDetails(PreviewMandateRequest.Details.newBuilder().setLocale(row.description()))
                    .build());
        }
    }

    /** Hands rows to acme.ticketing.v1.TicketQueryService. */
    static final class TicketQuerySink implements Sink {
        private final TicketQueryServiceGrpc.TicketQueryServiceBlockingStub stub;

        TicketQuerySink(ChannelRegistry channels) {
            this.stub = TicketQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ticketing.v1.TicketQueryService"));
        }

        @Override
        public void apply(Entry row) {
            stub.countTickets(CountTicketsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(row.name()))
                    .build());
        }
    }

    /** Passes rows to acme.collections.v1.WriteOffWorkflowService. */
    static final class WriteOffWorkflowSink implements Sink {
        private final WriteOffWorkflowServiceGrpc.WriteOffWorkflowServiceBlockingStub stub;

        WriteOffWorkflowSink(ChannelRegistry channels) {
            this.stub = WriteOffWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.WriteOffWorkflowService"));
        }

        @Override
        public void apply(Entry row) {
            stub.startWriteOffWorkflow(StartWriteOffWorkflowRequest.newBuilder()
                    .setWriteOff(WriteOff.newBuilder().setNumber(row.status()))
                    .setDetails(StartWriteOffWorkflowRequest.Details.newBuilder().setInitiatedBy(row.name()))
                    .build());
        }
    }

    /** Writes rows to acme.billing.v1.InvoiceApprovalService. */
    static final class InvoiceApprovalSink implements Sink {
        private final InvoiceApprovalServiceGrpc.InvoiceApprovalServiceBlockingStub stub;

        InvoiceApprovalSink(ChannelRegistry channels) {
            this.stub = InvoiceApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.InvoiceApprovalService"));
        }

        @Override
        public void apply(Entry row) {
            stub.recallInvoice(RecallInvoiceRequest.newBuilder()
                    .setReason(row.correlationId())
                    .setInvoice(Invoice.newBuilder().setNotes(row.description()))
                    .setDetails(RecallInvoiceRequest.Details.newBuilder().setApproverEmail(row.name()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = FeatureFlagQueryServiceGrpc.newBlockingStub(channels.lookup("acme.featureflags.v1.FeatureFlagQueryService"));
        var found = reader.lookupFeatureFlag(LookupFeatureFlagRequest.newBuilder().setFeatureFlagId("main-export-feature-flag-name").build());
        Entry row = new Entry(
                found.getFeatureFlag().getName(),
                Text.normalize(found.getFeatureFlag().getDescription()),
                found.getResult().getCorrelationId(),
                found.getResult().getStatus());
        Map<String, Supplier<Sink>> factories = Map.of(
                "mandate-validation", () -> new MandateValidationSink(channels),
                "ticket-query", () -> new TicketQuerySink(channels),
                "write-off-workflow", () -> new WriteOffWorkflowSink(channels),
                "invoice-approval", () -> new InvoiceApprovalSink(channels));
        factories.get("ticket-query").get().apply(row);
    }
}
