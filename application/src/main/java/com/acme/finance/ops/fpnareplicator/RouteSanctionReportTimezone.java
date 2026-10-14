package com.acme.finance.ops.fpnareplicator;

import com.acme.compliance.v1.GenerateSanctionReportRequest;
import com.acme.compliance.v1.SanctionReportingServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.merchandising.v1.CollectionQueryServiceGrpc;
import com.acme.merchandising.v1.CountCollectionsRequest;

/** Reads acme.compliance.v1.SanctionReportingService/GenerateSanctionReport and hands what it keeps to acme.merchandising.v1.CollectionQueryService. */
final class RouteSanctionReportTimezone {
    private RouteSanctionReportTimezone() {}

    /** What the job keeps of each GenerateSanctionReport response. */
    record Snapshot(String timezone, String reportId) {}

    /** Writes items to acme.merchandising.v1.CollectionQueryService. */
    static final class CollectionQueryHandoff {
        private final CollectionQueryServiceGrpc.CollectionQueryServiceBlockingStub stub;

        CollectionQueryHandoff(ChannelRegistry channels) {
            this.stub = CollectionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.merchandising.v1.CollectionQueryService"));
        }

        void deliver(Snapshot item) {
            stub.countCollections(CountCollectionsRequest.newBuilder()
                    .setFilter(CountCollectionsRequest.Filter.newBuilder().setOwnerId(item.timezone()).setQuery(item.reportId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = SanctionReportingServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionReportingService"));
        var found = upstream.generateSanctionReport(GenerateSanctionReportRequest.newBuilder().setSanctionId("current-route-sanction-report-timezone").build());
        Snapshot item = new Snapshot(found.getPeriod().getTimezone(), Text.normalize(found.getReportId()));
        new CollectionQueryHandoff(channels).deliver(item);
    }
}
