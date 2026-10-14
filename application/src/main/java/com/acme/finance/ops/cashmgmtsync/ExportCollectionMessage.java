package com.acme.finance.ops.cashmgmtsync;

import com.acme.assets.v1.FixedAsset;
import com.acme.assets.v1.FixedAssetWorkflowServiceGrpc;
import com.acme.assets.v1.SignalFixedAssetWorkflowRequest;
import com.acme.expenses.v1.MileageClaim;
import com.acme.expenses.v1.MileageClaimValidationServiceGrpc;
import com.acme.expenses.v1.NormalizeMileageClaimRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.FinanceWorkspaceNotificationServiceGrpc;
import com.acme.financeportal.v1.ListFinanceWorkspaceSubscriptionsRequest;
import com.acme.merchandising.v1.CollectionQueryServiceGrpc;
import com.acme.merchandising.v1.LookupCollectionRequest;

/** Reads acme.merchandising.v1.CollectionQueryService/LookupCollection and hands what it keeps to the destination of its kind. */
final class ExportCollectionMessage {
    private ExportCollectionMessage() {}

    /** What the job keeps of each LookupCollection response. */
    record Row(String message, String collectionId) {}

    /** Where the job hands each entry. */
    interface Destination {
        void apply(Row entry);
    }

    /** Hands entries to acme.assets.v1.FixedAssetWorkflowService. */
    static final class FixedAssetWorkflowDestination implements Destination {
        private final FixedAssetWorkflowServiceGrpc.FixedAssetWorkflowServiceBlockingStub stub;

        FixedAssetWorkflowDestination(ChannelRegistry channels) {
            this.stub = FixedAssetWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetWorkflowService"));
        }

        @Override
        public void apply(Row entry) {
            stub.signalFixedAssetWorkflow(SignalFixedAssetWorkflowRequest.newBuilder()
                    .setFixedAsset(FixedAsset.newBuilder().setName(entry.collectionId()))
                    .setFixedAssetId(entry.message())
                    .build());
        }
    }

    /** Writes entries to acme.expenses.v1.MileageClaimValidationService. */
    static final class MileageClaimValidationDestination implements Destination {
        private final MileageClaimValidationServiceGrpc.MileageClaimValidationServiceBlockingStub stub;

        MileageClaimValidationDestination(ChannelRegistry channels) {
            this.stub = MileageClaimValidationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.MileageClaimValidationService"));
        }

        @Override
        public void apply(Row entry) {
            stub.normalizeMileageClaim(NormalizeMileageClaimRequest.newBuilder()
                    .setDetails(NormalizeMileageClaimRequest.Details.newBuilder().setLocale(entry.collectionId()))
                    .setMileageClaim(MileageClaim.newBuilder().setNotes(entry.message()))
                    .build());
        }
    }

    /** Passes entries to acme.financeportal.v1.FinanceWorkspaceNotificationService. */
    static final class FinanceWorkspaceNotificationDestination implements Destination {
        private final FinanceWorkspaceNotificationServiceGrpc.FinanceWorkspaceNotificationServiceBlockingStub stub;

        FinanceWorkspaceNotificationDestination(ChannelRegistry channels) {
            this.stub = FinanceWorkspaceNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.FinanceWorkspaceNotificationService"));
        }

        @Override
        public void apply(Row entry) {
            stub.listFinanceWorkspaceSubscriptions(ListFinanceWorkspaceSubscriptionsRequest.newBuilder()
                    .setOrderBy(entry.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CollectionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.merchandising.v1.CollectionQueryService"));
        var found = reader.lookupCollection(LookupCollectionRequest.newBuilder().setCollectionId("primary-export-collection-message").build());
        Row entry = new Row(
                Text.normalize(found.getResult().getMessage()),
                Text.normalize(found.getCollection().getCollectionId()));
        dispatchExportCollectionMessage("fixed-asset-workflow", entry, channels);
    }

    /** Hands an entry to the destination of its kind. */
    static void dispatchExportCollectionMessage(String kind, Row entry, ChannelRegistry channels) {
        Destination destination = null;
        switch (kind) {
            case "fixed-asset-workflow" -> destination = new FixedAssetWorkflowDestination(channels);
            case "mileage-claim-validation" -> destination = new MileageClaimValidationDestination(channels);
            case "finance-workspace-notification" -> destination = new FinanceWorkspaceNotificationDestination(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        destination.apply(entry);
    }
}
