package com.acme.finance.ops.taxopsrelay;

import com.acme.assets.v1.AssetTransferLifecycleServiceGrpc;
import com.acme.assets.v1.Disposal;
import com.acme.assets.v1.DisposalApprovalServiceGrpc;
import com.acme.assets.v1.ExpireAssetTransferRequest;
import com.acme.assets.v1.RecallDisposalRequest;
import com.acme.contracts.v1.CheckObligationEligibilityRequest;
import com.acme.contracts.v1.Obligation;
import com.acme.contracts.v1.ObligationValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.treasury.v1.CashPositionLifecycleServiceGrpc;
import com.acme.treasury.v1.ReinstateCashPositionRequest;
import java.util.Map;

/** Reads acme.assets.v1.AssetTransferLifecycleService/ExpireAssetTransfer and hands what it keeps to the sink of its kind. */
final class PushAssetTransferStatus {
    private PushAssetTransferStatus() {}

    /** What the job keeps of each ExpireAssetTransfer response. */
    record Entry(String status, String message, String number, String referenceId) {}

    /** Where the job hands each row. */
    interface Sink {
        void write(Entry row);
    }

    /** Writes rows to acme.contracts.v1.ObligationValidationService. */
    static final class ObligationValidationSink implements Sink {
        private final ObligationValidationServiceGrpc.ObligationValidationServiceBlockingStub stub;

        ObligationValidationSink(ChannelRegistry channels) {
            this.stub = ObligationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ObligationValidationService"));
        }

        @Override
        public void write(Entry row) {
            stub.checkObligationEligibility(CheckObligationEligibilityRequest.newBuilder()
                    .setObligation(Obligation.newBuilder().setSubject(row.number()))
                    .build());
        }
    }

    /** Hands rows to acme.assets.v1.DisposalApprovalService. */
    static final class DisposalApprovalSink implements Sink {
        private final DisposalApprovalServiceGrpc.DisposalApprovalServiceBlockingStub stub;

        DisposalApprovalSink(ChannelRegistry channels) {
            this.stub = DisposalApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalApprovalService"));
        }

        @Override
        public void write(Entry row) {
            stub.recallDisposal(RecallDisposalRequest.newBuilder()
                    .setReason(row.status())
                    .setDetails(RecallDisposalRequest.Details.newBuilder().setComment(row.message()))
                    .setDisposal(Disposal.newBuilder().setDisposalId(row.referenceId()))
                    .build());
        }
    }

    /** Sends rows to acme.treasury.v1.CashPositionLifecycleService. */
    static final class CashPositionLifecycleSink implements Sink {
        private final CashPositionLifecycleServiceGrpc.CashPositionLifecycleServiceBlockingStub stub;

        CashPositionLifecycleSink(ChannelRegistry channels) {
            this.stub = CashPositionLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionLifecycleService"));
        }

        @Override
        public void write(Entry row) {
            stub.reinstateCashPosition(ReinstateCashPositionRequest.newBuilder()
                    .setCashPositionId(row.status())
                    .setReason(row.referenceId())
                    .setDetails(ReinstateCashPositionRequest.Details.newBuilder().setReasonCode(row.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = AssetTransferLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.AssetTransferLifecycleService"));
        var found = reader.expireAssetTransfer(ExpireAssetTransferRequest.newBuilder().setAssetTransferId("primary-push-asset-transfer-status").build());
        Entry row = new Entry(
                found.getResult().getStatus(),
                found.getResult().getMessage(),
                found.getAssetTransfer().getNumber(),
                found.getOutcome().getReferenceId());
        routePushAssetTransferStatus("obligation-validation", row, Map.of(
                "obligation-validation", new ObligationValidationSink(channels),
                "disposal-approval", new DisposalApprovalSink(channels),
                "cash-position-lifecycle", new CashPositionLifecycleSink(channels)));
    }

    /** Hands a row to the sink registered for its kind. */
    static void routePushAssetTransferStatus(String kind, Entry row, Map<String, Sink> registry) {
        Sink sink = registry.get(kind);
        if (sink == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        sink.write(row);
    }
}
