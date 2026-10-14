package com.acme.finance.ops.taxopsrelay;

import com.acme.accounting.v1.AllocationValidationServiceGrpc;
import com.acme.accounting.v1.ExplainAllocationDecisionRequest;
import com.acme.assets.v1.AssetTransferSyncServiceGrpc;
import com.acme.assets.v1.PushAssetTransferRequest;
import com.acme.budgeting.v1.BudgetValidationServiceGrpc;
import com.acme.budgeting.v1.PreviewBudgetRequest;
import com.acme.customers.v1.NormalizePreferenceRequest;
import com.acme.customers.v1.Preference;
import com.acme.customers.v1.PreferenceValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.budgeting.v1.BudgetValidationService/PreviewBudget and hands what it keeps to the handoff of its kind. */
final class ExportBudgetCode {
    private ExportBudgetCode() {}

    /** What the job keeps of each PreviewBudget response. */
    record Extract(String currencyCode, String message) {}

    /** Where the job hands each item. */
    interface Handoff {
        void apply(Extract item);
    }

    /** Writes items to acme.customers.v1.PreferenceValidationService. */
    static final class PreferenceValidationHandoff implements Handoff {
        private final PreferenceValidationServiceGrpc.PreferenceValidationServiceBlockingStub stub;

        PreferenceValidationHandoff(ChannelRegistry channels) {
            this.stub = PreferenceValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceValidationService"));
        }

        @Override
        public void apply(Extract item) {
            stub.normalizePreference(NormalizePreferenceRequest.newBuilder()
                    .setPreference(Preference.newBuilder().setDescription(item.message()))
                    .build());
        }
    }

    /** Passes items to acme.accounting.v1.AllocationValidationService. */
    static final class AllocationValidationHandoff implements Handoff {
        private final AllocationValidationServiceGrpc.AllocationValidationServiceBlockingStub stub;

        AllocationValidationHandoff(ChannelRegistry channels) {
            this.stub = AllocationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AllocationValidationService"));
        }

        @Override
        public void apply(Extract item) {
            stub.explainAllocationDecision(ExplainAllocationDecisionRequest.newBuilder()
                    .setAllocationId(item.message())
                    .build());
        }
    }

    /** Hands items to acme.assets.v1.AssetTransferSyncService. */
    static final class AssetTransferSyncHandoff implements Handoff {
        private final AssetTransferSyncServiceGrpc.AssetTransferSyncServiceBlockingStub stub;

        AssetTransferSyncHandoff(ChannelRegistry channels) {
            this.stub = AssetTransferSyncServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.AssetTransferSyncService"));
        }

        @Override
        public void apply(Extract item) {
            stub.pushAssetTransfer(PushAssetTransferRequest.newBuilder()
                    .setReason(item.message())
                    .setAssetTransferId(item.currencyCode())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = BudgetValidationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetValidationService"));
        var response = origin.previewBudget(PreviewBudgetRequest.newBuilder().setBudgetId("default-export-budget-code").build());
        Extract item = new Extract(response.getBudget().getCurrencyCode(), response.getResult().getMessage());
        Map<String, Handoff> registry = Map.of(
                "preference-validation", new PreferenceValidationHandoff(channels),
                "allocation-validation", new AllocationValidationHandoff(channels),
                "asset-transfer-sync", new AssetTransferSyncHandoff(channels));
        registry.get("asset-transfer-sync").apply(item);
    }
}
