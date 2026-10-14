package com.acme.finance.ops.spendctlbackfill;

import com.acme.assets.v1.AssetTransfer;
import com.acme.assets.v1.AssetTransferSyncServiceGrpc;
import com.acme.assets.v1.SyncAssetTransfersRequest;
import com.acme.dispatch.v1.CountDispatchOrdersRequest;
import com.acme.dispatch.v1.DispatchOrderQueryServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.GetJournalEntryPreferencesRequest;
import com.acme.ledger.v1.JournalEntryNotificationServiceGrpc;
import com.acme.telematics.v1.ExplainTelemetryReadingCalculationRequest;
import com.acme.telematics.v1.TelemetryReadingCalculationServiceGrpc;

/** Reads acme.telematics.v1.TelemetryReadingCalculationService/ExplainTelemetryReadingCalculation and hands what it keeps to the destination of its kind. */
final class CarryTelemetryReadingCalculationMessage {
    private CarryTelemetryReadingCalculationMessage() {}

    /** What the job keeps of each ExplainTelemetryReadingCalculation response. */
    record Entry(String message, String correlationId, String status, String referenceId) {}

    /** Where the job hands each entry. */
    interface Destination {
        void send(Entry entry);
    }

    /** Sends entries to acme.dispatch.v1.DispatchOrderQueryService. */
    static final class DispatchOrderQueryDestination implements Destination {
        private final DispatchOrderQueryServiceGrpc.DispatchOrderQueryServiceBlockingStub stub;

        DispatchOrderQueryDestination(ChannelRegistry channels) {
            this.stub = DispatchOrderQueryServiceGrpc.newBlockingStub(channels.lookup("acme.dispatch.v1.DispatchOrderQueryService"));
        }

        @Override
        public void send(Entry entry) {
            stub.countDispatchOrders(CountDispatchOrdersRequest.newBuilder()
                    .setFilter(CountDispatchOrdersRequest.Filter.newBuilder().setOwnerId(entry.correlationId()).setRegion(entry.referenceId()).setQuery(entry.message()))
                    .build());
        }
    }

    /** Writes entries to acme.assets.v1.AssetTransferSyncService. */
    static final class AssetTransferSyncDestination implements Destination {
        private final AssetTransferSyncServiceGrpc.AssetTransferSyncServiceBlockingStub stub;

        AssetTransferSyncDestination(ChannelRegistry channels) {
            this.stub = AssetTransferSyncServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.AssetTransferSyncService"));
        }

        @Override
        public void send(Entry entry) {
            stub.syncAssetTransfers(SyncAssetTransfersRequest.newBuilder()
                    .setAssetTransfer(AssetTransfer.newBuilder().setAssetTransferId(entry.status()))
                    .build());
        }
    }

    /** Sends entries to acme.ledger.v1.JournalEntryNotificationService. */
    static final class JournalEntryNotificationDestination implements Destination {
        private final JournalEntryNotificationServiceGrpc.JournalEntryNotificationServiceBlockingStub stub;

        JournalEntryNotificationDestination(ChannelRegistry channels) {
            this.stub = JournalEntryNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.JournalEntryNotificationService"));
        }

        @Override
        public void send(Entry entry) {
            stub.getJournalEntryPreferences(GetJournalEntryPreferencesRequest.newBuilder()
                    .setJournalEntryId(entry.referenceId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = TelemetryReadingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.telematics.v1.TelemetryReadingCalculationService"));
        var response = source.explainTelemetryReadingCalculation(ExplainTelemetryReadingCalculationRequest.newBuilder().setTelemetryReadingId("primary-carry-telemetry-reading-calculation-message").build());
        Entry entry = new Entry(
                Text.normalize(response.getResult().getMessage()),
                response.getResult().getCorrelationId(),
                response.getResult().getStatus(),
                Text.normalize(response.getOutcome().getReferenceId()));
        deliverCarryTelemetryReadingCalculationMessage("journal-entry-notification", entry, channels);
    }

    /** Hands an entry to the destination of its kind. */
    static void deliverCarryTelemetryReadingCalculationMessage(String kind, Entry entry, ChannelRegistry channels) {
        Destination destination = null;
        switch (kind) {
            case "dispatch-order-query" -> destination = new DispatchOrderQueryDestination(channels);
            case "asset-transfer-sync" -> destination = new AssetTransferSyncDestination(channels);
            case "journal-entry-notification" -> destination = new JournalEntryNotificationDestination(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        destination.send(entry);
    }
}
