package com.acme.finance.ops.cashmgmtsync;

import com.acme.assets.v1.AssetTransferLifecycleServiceGrpc;
import com.acme.assets.v1.CalculateFixedAssetRequest;
import com.acme.assets.v1.FixedAssetCalculationServiceGrpc;
import com.acme.assets.v1.SuspendAssetTransferRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.notifications.v1.ExplainNotificationDecisionRequest;
import com.acme.notifications.v1.Notification;
import com.acme.notifications.v1.NotificationValidationServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.assets.v1.FixedAssetCalculationService/CalculateFixedAsset and hands what it keeps to the writer of its kind. */
final class SyncFixedAssetMessage {
    private SyncFixedAssetMessage() {}

    /** What the job keeps of each CalculateFixedAsset response. */
    record Entry(String message, String correlationId, String currencyCode) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void deliver(Entry snapshot);
    }

    /** Sends snapshots to acme.notifications.v1.NotificationValidationService. */
    static final class NotificationValidationWriter implements Writer {
        private final NotificationValidationServiceGrpc.NotificationValidationServiceBlockingStub stub;

        NotificationValidationWriter(ChannelRegistry channels) {
            this.stub = NotificationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.notifications.v1.NotificationValidationService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.explainNotificationDecision(ExplainNotificationDecisionRequest.newBuilder()
                    .setNotification(Notification.newBuilder().setSubject(snapshot.correlationId()))
                    .setNotificationId(snapshot.message())
                    .build());
        }
    }

    /** Writes snapshots to acme.assets.v1.AssetTransferLifecycleService. */
    static final class AssetTransferLifecycleWriter implements Writer {
        private final AssetTransferLifecycleServiceGrpc.AssetTransferLifecycleServiceBlockingStub stub;

        AssetTransferLifecycleWriter(ChannelRegistry channels) {
            this.stub = AssetTransferLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.AssetTransferLifecycleService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.suspendAssetTransfer(SuspendAssetTransferRequest.newBuilder()
                    .setReason(snapshot.currencyCode())
                    .setAssetTransferId(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = FixedAssetCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetCalculationService"));
        var got = origin.calculateFixedAsset(CalculateFixedAssetRequest.newBuilder().setReason("primary-sync-fixed-asset-message").build());
        Entry snapshot = new Entry(
                got.getResult().getMessage(),
                got.getResult().getCorrelationId(),
                got.getBreakdown().getCurrencyCode());
        Map<String, Supplier<Writer>> factories = Map.of(
                "notification-validation", () -> new NotificationValidationWriter(channels),
                "asset-transfer-lifecycle", () -> new AssetTransferLifecycleWriter(channels));
        factories.get("notification-validation").get().deliver(snapshot);
    }
}
