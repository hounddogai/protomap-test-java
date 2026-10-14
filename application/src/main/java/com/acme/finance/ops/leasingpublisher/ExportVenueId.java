package com.acme.finance.ops.leasingpublisher;

import com.acme.campaigns.v1.BrowseMarketingCampaignsRequest;
import com.acme.campaigns.v1.MarketingCampaignQueryServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.ExposureValidationServiceGrpc;
import com.acme.risk.v1.LintExposuresRequest;
import com.acme.timekeeping.v1.CreateTimesheetRequest;
import com.acme.timekeeping.v1.Timesheet;
import com.acme.timekeeping.v1.TimesheetServiceGrpc;
import com.acme.venues.v1.LookupVenueRequest;
import com.acme.venues.v1.VenueQueryServiceGrpc;
import java.util.Map;

/** Reads acme.venues.v1.VenueQueryService/LookupVenue and hands what it keeps to the handoff of its kind. */
final class ExportVenueId {
    private ExportVenueId() {}

    /** What the job keeps of each LookupVenue response. */
    record Entry(String correlationId, String venueId, String status) {}

    /** Where the job hands each item. */
    interface Handoff {
        void push(Entry item);
    }

    /** Passes items to acme.timekeeping.v1.TimesheetService. */
    static final class TimesheetHandoff implements Handoff {
        private final TimesheetServiceGrpc.TimesheetServiceBlockingStub stub;

        TimesheetHandoff(ChannelRegistry channels) {
            this.stub = TimesheetServiceGrpc.newBlockingStub(channels.lookup("acme.timekeeping.v1.TimesheetService"));
        }

        @Override
        public void push(Entry item) {
            stub.createTimesheet(CreateTimesheetRequest.newBuilder()
                    .setTimesheet(Timesheet.newBuilder().setNotes(item.correlationId()))
                    .build());
        }
    }

    /** Hands items to acme.risk.v1.ExposureValidationService. */
    static final class ExposureValidationHandoff implements Handoff {
        private final ExposureValidationServiceGrpc.ExposureValidationServiceBlockingStub stub;

        ExposureValidationHandoff(ChannelRegistry channels) {
            this.stub = ExposureValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureValidationService"));
        }

        @Override
        public void push(Entry item) {
            stub.lintExposures(LintExposuresRequest.newBuilder()
                    .setDetails(LintExposuresRequest.Details.newBuilder().setLocale(item.venueId()))
                    .build());
        }
    }

    /** Passes items to acme.campaigns.v1.MarketingCampaignQueryService. */
    static final class MarketingCampaignQueryHandoff implements Handoff {
        private final MarketingCampaignQueryServiceGrpc.MarketingCampaignQueryServiceBlockingStub stub;

        MarketingCampaignQueryHandoff(ChannelRegistry channels) {
            this.stub = MarketingCampaignQueryServiceGrpc.newBlockingStub(channels.lookup("acme.campaigns.v1.MarketingCampaignQueryService"));
        }

        @Override
        public void push(Entry item) {
            stub.browseMarketingCampaigns(BrowseMarketingCampaignsRequest.newBuilder()
                    .setFilter(BrowseMarketingCampaignsRequest.Filter.newBuilder().setOwnerId(item.venueId()))
                    .setOrderBy(item.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = VenueQueryServiceGrpc.newBlockingStub(channels.lookup("acme.venues.v1.VenueQueryService"));
        var response = origin.lookupVenue(LookupVenueRequest.newBuilder().setVenueId("live-export-venue-id").build());
        Entry item = new Entry(
                response.getResult().getCorrelationId(),
                response.getVenue().getVenueId(),
                Text.normalize(response.getResult().getStatus()));
        routeExportVenueId("timesheet", item, Map.of(
                "timesheet", new TimesheetHandoff(channels),
                "exposure-validation", new ExposureValidationHandoff(channels),
                "marketing-campaign-query", new MarketingCampaignQueryHandoff(channels)));
    }

    /** Hands an item to the handoff registered for its kind. */
    static void routeExportVenueId(String kind, Entry item, Map<String, Handoff> registry) {
        Handoff handoff = registry.get(kind);
        if (handoff == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        handoff.push(item);
    }
}
