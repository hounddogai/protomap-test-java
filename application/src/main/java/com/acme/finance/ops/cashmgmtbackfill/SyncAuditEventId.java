package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.audit.v1.ArchiveAuditEventRequest;
import com.acme.audit.v1.AuditEventAdminServiceGrpc;
import com.acme.audit.v1.AuditTrailExportServiceGrpc;
import com.acme.audit.v1.GetAuditTrailExportRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fuel.v1.BrowseFuelCardsRequest;
import com.acme.fuel.v1.FuelCardQueryServiceGrpc;
import com.acme.search.v1.GetSearchIndexRequest;
import com.acme.search.v1.SearchIndexServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.audit.v1.AuditEventAdminService/ArchiveAuditEvent and hands what it keeps to the sink of its kind. */
final class SyncAuditEventId {
    private SyncAuditEventId() {}

    /** What the job keeps of each ArchiveAuditEvent response. */
    record Fields(String referenceId, String message, String auditEventId, String source) {}

    /** Where the job hands each row. */
    interface Sink {
        void write(Fields row);
    }

    /** Writes rows to acme.search.v1.SearchIndexService. */
    static final class SearchIndexSink implements Sink {
        private final SearchIndexServiceGrpc.SearchIndexServiceBlockingStub stub;

        SearchIndexSink(ChannelRegistry channels) {
            this.stub = SearchIndexServiceGrpc.newBlockingStub(channels.lookup("acme.search.v1.SearchIndexService"));
        }

        @Override
        public void write(Fields row) {
            stub.getSearchIndex(GetSearchIndexRequest.newBuilder().setSearchIndexId(row.auditEventId()).build());
        }
    }

    /** Writes rows to acme.audit.v1.AuditTrailExportService. */
    static final class AuditTrailExportSink implements Sink {
        private final AuditTrailExportServiceGrpc.AuditTrailExportServiceBlockingStub stub;

        AuditTrailExportSink(ChannelRegistry channels) {
            this.stub = AuditTrailExportServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailExportService"));
        }

        @Override
        public void write(Fields row) {
            stub.getAuditTrailExport(GetAuditTrailExportRequest.newBuilder()
                    .setAuditTrailId(row.auditEventId())
                    .build());
        }
    }

    /** Hands rows to acme.fuel.v1.FuelCardQueryService. */
    static final class FuelCardQuerySink implements Sink {
        private final FuelCardQueryServiceGrpc.FuelCardQueryServiceBlockingStub stub;

        FuelCardQuerySink(ChannelRegistry channels) {
            this.stub = FuelCardQueryServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardQueryService"));
        }

        @Override
        public void write(Fields row) {
            stub.browseFuelCards(BrowseFuelCardsRequest.newBuilder().setOrderBy(row.source()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = AuditEventAdminServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventAdminService"));
        var got = reader.archiveAuditEvent(ArchiveAuditEventRequest.newBuilder().setReason("primary-sync-audit-event-id").build());
        Fields row = new Fields(
                got.getOutcome().getReferenceId(),
                got.getOutcome().getMessage(),
                got.getAuditEvent().getAuditEventId(),
                got.getAuditEvent().getSource());
        Map<String, Supplier<Sink>> factories = Map.of(
                "search-index", () -> new SearchIndexSink(channels),
                "audit-trail-export", () -> new AuditTrailExportSink(channels),
                "fuel-card-query", () -> new FuelCardQuerySink(channels));
        factories.get("fuel-card-query").get().write(row);
    }
}
