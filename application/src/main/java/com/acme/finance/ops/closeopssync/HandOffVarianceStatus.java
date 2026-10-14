package com.acme.finance.ops.closeopssync;

import com.acme.accounting.v1.AccrualApprovalServiceGrpc;
import com.acme.accounting.v1.ApproveAccrualRequest;
import com.acme.budgeting.v1.ExpireForecastRequest;
import com.acme.budgeting.v1.ForecastLifecycleServiceGrpc;
import com.acme.budgeting.v1.RecallVarianceRequest;
import com.acme.budgeting.v1.VarianceApprovalServiceGrpc;
import com.acme.expenses.v1.MileageClaimReportingServiceGrpc;
import com.acme.expenses.v1.ShareMileageClaimReportRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ratelimiting.v1.BrowseRateLimitsRequest;
import com.acme.ratelimiting.v1.RateLimitQueryServiceGrpc;
import java.util.Map;

/** Reads acme.budgeting.v1.VarianceApprovalService/RecallVariance and hands what it keeps to the destination of its kind. */
final class HandOffVarianceStatus {
    private HandOffVarianceStatus() {}

    /** What the job keeps of each RecallVariance response. */
    record Entry(String status, String message, String resultStatus, String outcomeMessage) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void deliver(Entry snapshot);
    }

    /** Sends snapshots to acme.ratelimiting.v1.RateLimitQueryService. */
    static final class RateLimitQueryDestination implements Destination {
        private final RateLimitQueryServiceGrpc.RateLimitQueryServiceBlockingStub stub;

        RateLimitQueryDestination(ChannelRegistry channels) {
            this.stub = RateLimitQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitQueryService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.browseRateLimits(BrowseRateLimitsRequest.newBuilder()
                    .setFilter(BrowseRateLimitsRequest.Filter.newBuilder().setRegion(snapshot.resultStatus()))
                    .build());
        }
    }

    /** Hands snapshots to acme.budgeting.v1.ForecastLifecycleService. */
    static final class ForecastLifecycleDestination implements Destination {
        private final ForecastLifecycleServiceGrpc.ForecastLifecycleServiceBlockingStub stub;

        ForecastLifecycleDestination(ChannelRegistry channels) {
            this.stub = ForecastLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastLifecycleService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.expireForecast(ExpireForecastRequest.newBuilder()
                    .setDetails(ExpireForecastRequest.Details.newBuilder().setReasonCode(snapshot.resultStatus()))
                    .setForecastId(snapshot.outcomeMessage())
                    .setReason(snapshot.message())
                    .build());
        }
    }

    /** Writes snapshots to acme.expenses.v1.MileageClaimReportingService. */
    static final class MileageClaimReportingDestination implements Destination {
        private final MileageClaimReportingServiceGrpc.MileageClaimReportingServiceBlockingStub stub;

        MileageClaimReportingDestination(ChannelRegistry channels) {
            this.stub = MileageClaimReportingServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.MileageClaimReportingService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.shareMileageClaimReport(ShareMileageClaimReportRequest.newBuilder()
                    .setDetails(ShareMileageClaimReportRequest.Details.newBuilder().setChannel(snapshot.outcomeMessage()))
                    .setMileageClaimId(snapshot.status())
                    .build());
        }
    }

    /** Passes snapshots to acme.accounting.v1.AccrualApprovalService. */
    static final class AccrualApprovalDestination implements Destination {
        private final AccrualApprovalServiceGrpc.AccrualApprovalServiceBlockingStub stub;

        AccrualApprovalDestination(ChannelRegistry channels) {
            this.stub = AccrualApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualApprovalService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.approveAccrual(ApproveAccrualRequest.newBuilder()
                    .setDetails(ApproveAccrualRequest.Details.newBuilder().setComment(snapshot.outcomeMessage()).setApproverEmail(snapshot.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = VarianceApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceApprovalService"));
        var response = upstream.recallVariance(RecallVarianceRequest.newBuilder().setReason("primary-hand-off-variance-status").build());
        Entry snapshot = new Entry(
                Text.normalize(response.getOutcome().getStatus()),
                response.getResult().getMessage(),
                response.getResult().getStatus(),
                Text.normalize(response.getOutcome().getMessage()));
        routeHandOffVarianceStatus("accrual-approval", snapshot, Map.of(
                "rate-limit-query", new RateLimitQueryDestination(channels),
                "forecast-lifecycle", new ForecastLifecycleDestination(channels),
                "mileage-claim-reporting", new MileageClaimReportingDestination(channels),
                "accrual-approval", new AccrualApprovalDestination(channels)));
    }

    /** Hands a snapshot to the destination registered for its kind. */
    static void routeHandOffVarianceStatus(String kind, Entry snapshot, Map<String, Destination> registry) {
        Destination destination = registry.get(kind);
        if (destination == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        destination.deliver(snapshot);
    }
}
