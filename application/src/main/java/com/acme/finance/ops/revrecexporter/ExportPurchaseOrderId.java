package com.acme.finance.ops.revrecexporter;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.SyncUnderwritingsRequest;
import com.acme.insurance.v1.Underwriting;
import com.acme.insurance.v1.UnderwritingSyncServiceGrpc;
import com.acme.ledger.v1.AnnotateJournalEntryVersionRequest;
import com.acme.ledger.v1.JournalEntryHistoryServiceGrpc;
import com.acme.procurement.v1.PurchaseOrderLifecycleServiceGrpc;
import com.acme.procurement.v1.TerminatePurchaseOrderRequest;
import java.util.Map;

/** Reads acme.procurement.v1.PurchaseOrderLifecycleService/TerminatePurchaseOrder and hands what it keeps to the writer of its kind. */
final class ExportPurchaseOrderId {
    private ExportPurchaseOrderId() {}

    /** What the job keeps of each TerminatePurchaseOrder response. */
    record Row(String referenceId, String purchaseOrderId, String status, String message) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void send(Row snapshot);
    }

    /** Hands snapshots to acme.ledger.v1.JournalEntryHistoryService. */
    static final class JournalEntryHistoryWriter implements Writer {
        private final JournalEntryHistoryServiceGrpc.JournalEntryHistoryServiceBlockingStub stub;

        JournalEntryHistoryWriter(ChannelRegistry channels) {
            this.stub = JournalEntryHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.JournalEntryHistoryService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.annotateJournalEntryVersion(AnnotateJournalEntryVersionRequest.newBuilder()
                    .setJournalEntryId(snapshot.purchaseOrderId())
                    .setDetails(AnnotateJournalEntryVersionRequest.Details.newBuilder().setAuthorEmail(snapshot.message()))
                    .build());
        }
    }

    /** Hands snapshots to acme.insurance.v1.UnderwritingSyncService. */
    static final class UnderwritingSyncWriter implements Writer {
        private final UnderwritingSyncServiceGrpc.UnderwritingSyncServiceBlockingStub stub;

        UnderwritingSyncWriter(ChannelRegistry channels) {
            this.stub = UnderwritingSyncServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.UnderwritingSyncService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.syncUnderwritings(SyncUnderwritingsRequest.newBuilder()
                    .setDetails(SyncUnderwritingsRequest.Details.newBuilder().setResolution(snapshot.status()))
                    .setUnderwriting(Underwriting.newBuilder().setSubject(snapshot.purchaseOrderId()).setUnderwritingId(snapshot.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = PurchaseOrderLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderLifecycleService"));
        var reply = upstream.terminatePurchaseOrder(TerminatePurchaseOrderRequest.newBuilder().setReason("current-export-purchase-order-id").build());
        Row snapshot = new Row(
                reply.getOutcome().getReferenceId(),
                reply.getPurchaseOrder().getPurchaseOrderId(),
                reply.getOutcome().getStatus(),
                reply.getResult().getMessage());
        Map<String, Writer> registry = Map.of(
                "journal-entry-history", new JournalEntryHistoryWriter(channels),
                "underwriting-sync", new UnderwritingSyncWriter(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("journal-entry-history")) {
                continue;
            }
            registry.get(kind).send(snapshot);
        }
    }
}
