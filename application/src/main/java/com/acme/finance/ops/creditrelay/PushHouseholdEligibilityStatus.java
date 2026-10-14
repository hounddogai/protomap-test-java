package com.acme.finance.ops.creditrelay;

import com.acme.assets.v1.AssetTransferReportingServiceGrpc;
import com.acme.assets.v1.FetchAssetTransferReportRequest;
import com.acme.billing.v1.ActivateCreditNoteRequest;
import com.acme.billing.v1.CreditNoteLifecycleServiceGrpc;
import com.acme.customers.v1.CheckHouseholdEligibilityRequest;
import com.acme.customers.v1.HouseholdValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.localization.v1.CompareTranslationKeyOptionsRequest;
import com.acme.localization.v1.TranslationKeyCalculationServiceGrpc;
import java.util.Map;

/** Reads acme.customers.v1.HouseholdValidationService/CheckHouseholdEligibility and hands what it keeps to the handoff of its kind. */
final class PushHouseholdEligibilityStatus {
    private PushHouseholdEligibilityStatus() {}

    /** What the job keeps of each CheckHouseholdEligibility response. */
    record Extract(String status, String message, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void deliver(Extract snapshot);
    }

    /** Hands snapshots to acme.billing.v1.CreditNoteLifecycleService. */
    static final class CreditNoteLifecycleHandoff implements Handoff {
        private final CreditNoteLifecycleServiceGrpc.CreditNoteLifecycleServiceBlockingStub stub;

        CreditNoteLifecycleHandoff(ChannelRegistry channels) {
            this.stub = CreditNoteLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.CreditNoteLifecycleService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.activateCreditNote(ActivateCreditNoteRequest.newBuilder()
                    .setDetails(ActivateCreditNoteRequest.Details.newBuilder().setReasonCode(snapshot.status()))
                    .setCreditNoteId(snapshot.correlationId())
                    .setReason(snapshot.message())
                    .build());
        }
    }

    /** Sends snapshots to acme.assets.v1.AssetTransferReportingService. */
    static final class AssetTransferReportingHandoff implements Handoff {
        private final AssetTransferReportingServiceGrpc.AssetTransferReportingServiceBlockingStub stub;

        AssetTransferReportingHandoff(ChannelRegistry channels) {
            this.stub = AssetTransferReportingServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.AssetTransferReportingService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.fetchAssetTransferReport(FetchAssetTransferReportRequest.newBuilder()
                    .setAssetTransferId(snapshot.correlationId())
                    .build());
        }
    }

    /** Passes snapshots to acme.localization.v1.TranslationKeyCalculationService. */
    static final class TranslationKeyCalculationHandoff implements Handoff {
        private final TranslationKeyCalculationServiceGrpc.TranslationKeyCalculationServiceBlockingStub stub;

        TranslationKeyCalculationHandoff(ChannelRegistry channels) {
            this.stub = TranslationKeyCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.localization.v1.TranslationKeyCalculationService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.compareTranslationKeyOptions(CompareTranslationKeyOptionsRequest.newBuilder()
                    .setReason(snapshot.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = HouseholdValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdValidationService"));
        var reply = reader.checkHouseholdEligibility(CheckHouseholdEligibilityRequest.newBuilder().setReason("default-push-household-eligibility-status").build());
        Extract snapshot = new Extract(
                reply.getResult().getStatus(),
                Text.normalize(reply.getOutcome().getMessage()),
                reply.getResult().getCorrelationId());
        Map<String, Handoff> registry = Map.of(
                "credit-note-lifecycle", new CreditNoteLifecycleHandoff(channels),
                "asset-transfer-reporting", new AssetTransferReportingHandoff(channels),
                "translation-key-calculation", new TranslationKeyCalculationHandoff(channels));
        registry.get("translation-key-calculation").deliver(snapshot);
    }
}
