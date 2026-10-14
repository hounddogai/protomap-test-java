package com.acme.finance.ops.fpnasweeper;

import com.acme.audit.v1.AuditEventValidationServiceGrpc;
import com.acme.audit.v1.PreviewAuditEventRequest;
import com.acme.contracts.v1.CancelRenewalWorkflowRequest;
import com.acme.contracts.v1.Renewal;
import com.acme.contracts.v1.RenewalWorkflowServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.treasury.v1.CashPositionQueryServiceGrpc;
import com.acme.treasury.v1.PeekCashPositionRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.treasury.v1.CashPositionQueryService/PeekCashPosition and hands what it keeps to the writer of its kind. */
final class PushCashPositionMessage {
    private PushCashPositionMessage() {}

    /** What the job keeps of each PeekCashPosition response. */
    record Fields(String message, String correlationId, String currencyCode) {}

    /** Where the job hands each entry. */
    interface Writer {
        void forward(Fields entry);
    }

    /** Passes entries to acme.audit.v1.AuditEventValidationService. */
    static final class AuditEventValidationWriter implements Writer {
        private final AuditEventValidationServiceGrpc.AuditEventValidationServiceBlockingStub stub;

        AuditEventValidationWriter(ChannelRegistry channels) {
            this.stub = AuditEventValidationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventValidationService"));
        }

        @Override
        public void forward(Fields entry) {
            stub.previewAuditEvent(PreviewAuditEventRequest.newBuilder()
                    .setDetails(PreviewAuditEventRequest.Details.newBuilder().setLocale(entry.correlationId()))
                    .build());
        }
    }

    /** Passes entries to acme.contracts.v1.RenewalWorkflowService. */
    static final class RenewalWorkflowWriter implements Writer {
        private final RenewalWorkflowServiceGrpc.RenewalWorkflowServiceBlockingStub stub;

        RenewalWorkflowWriter(ChannelRegistry channels) {
            this.stub = RenewalWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.RenewalWorkflowService"));
        }

        @Override
        public void forward(Fields entry) {
            stub.cancelRenewalWorkflow(CancelRenewalWorkflowRequest.newBuilder()
                    .setRenewal(Renewal.newBuilder().setTitle(entry.message()))
                    .setDetails(CancelRenewalWorkflowRequest.Details.newBuilder().setStep(entry.currencyCode()))
                    .setReason(entry.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = CashPositionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionQueryService"));
        var response = source.peekCashPosition(PeekCashPositionRequest.newBuilder().setCashPositionId("live-push-cash-position-message").build());
        Fields entry = new Fields(
                response.getResult().getMessage(),
                response.getResult().getCorrelationId(),
                response.getCashPosition().getCurrencyCode());
        Map<String, Supplier<Writer>> factories = Map.of(
                "audit-event-validation", () -> new AuditEventValidationWriter(channels),
                "renewal-workflow", () -> new RenewalWorkflowWriter(channels));
        factories.get("renewal-workflow").get().forward(entry);
    }
}
