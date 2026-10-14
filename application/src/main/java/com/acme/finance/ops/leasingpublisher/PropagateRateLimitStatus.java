package com.acme.finance.ops.leasingpublisher;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.FiscalPeriodExportServiceGrpc;
import com.acme.ledger.v1.FiscalPeriodHistoryServiceGrpc;
import com.acme.ledger.v1.ListFiscalPeriodVersionsRequest;
import com.acme.ledger.v1.ScheduleFiscalPeriodExportRequest;
import com.acme.ratelimiting.v1.LookupRateLimitRequest;
import com.acme.ratelimiting.v1.RateLimitQueryServiceGrpc;
import com.acme.recruiting.v1.JobOpeningQueryServiceGrpc;
import com.acme.recruiting.v1.PeekJobOpeningRequest;
import java.util.Map;

/** Reads acme.ratelimiting.v1.RateLimitQueryService/LookupRateLimit and hands what it keeps to the sink of its kind. */
final class PropagateRateLimitStatus {
    private PropagateRateLimitStatus() {}

    /** What the job keeps of each LookupRateLimit response. */
    record Snapshot(String status, String name) {}

    /** Where the job hands each row. */
    interface Sink {
        void send(Snapshot row);
    }

    /** Hands rows to acme.ledger.v1.FiscalPeriodExportService. */
    static final class FiscalPeriodExportSink implements Sink {
        private final FiscalPeriodExportServiceGrpc.FiscalPeriodExportServiceBlockingStub stub;

        FiscalPeriodExportSink(ChannelRegistry channels) {
            this.stub = FiscalPeriodExportServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodExportService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.scheduleFiscalPeriodExport(ScheduleFiscalPeriodExportRequest.newBuilder()
                    .setReason(row.status())
                    .setFiscalPeriodId(row.name())
                    .build());
        }
    }

    /** Sends rows to acme.recruiting.v1.JobOpeningQueryService. */
    static final class JobOpeningQuerySink implements Sink {
        private final JobOpeningQueryServiceGrpc.JobOpeningQueryServiceBlockingStub stub;

        JobOpeningQuerySink(ChannelRegistry channels) {
            this.stub = JobOpeningQueryServiceGrpc.newBlockingStub(channels.lookup("acme.recruiting.v1.JobOpeningQueryService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.peekJobOpening(PeekJobOpeningRequest.newBuilder().setJobOpeningId(row.status()).build());
        }
    }

    /** Sends rows to acme.ledger.v1.FiscalPeriodHistoryService. */
    static final class FiscalPeriodHistorySink implements Sink {
        private final FiscalPeriodHistoryServiceGrpc.FiscalPeriodHistoryServiceBlockingStub stub;

        FiscalPeriodHistorySink(ChannelRegistry channels) {
            this.stub = FiscalPeriodHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodHistoryService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.listFiscalPeriodVersions(ListFiscalPeriodVersionsRequest.newBuilder()
                    .setFilter(ListFiscalPeriodVersionsRequest.Filter.newBuilder().setQuery(row.name()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RateLimitQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitQueryService"));
        var got = source.lookupRateLimit(LookupRateLimitRequest.newBuilder().setRateLimitId("main-propagate-rate-limit-status").build());
        Snapshot row = new Snapshot(got.getResult().getStatus(), got.getRateLimit().getName());
        Map<String, Sink> registry = Map.of(
                "fiscal-period-export", new FiscalPeriodExportSink(channels),
                "job-opening-query", new JobOpeningQuerySink(channels),
                "fiscal-period-history", new FiscalPeriodHistorySink(channels));
        registry.get("job-opening-query").send(row);
    }
}
