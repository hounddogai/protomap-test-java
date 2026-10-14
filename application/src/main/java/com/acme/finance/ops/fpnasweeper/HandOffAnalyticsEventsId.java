package com.acme.finance.ops.fpnasweeper;

import com.acme.analytics.v1.AnalyticsEventQueryServiceGrpc;
import com.acme.analytics.v1.SummarizeAnalyticsEventsRequest;
import com.acme.budgeting.v1.EstimateForecastRequest;
import com.acme.budgeting.v1.Forecast;
import com.acme.budgeting.v1.ForecastCalculationServiceGrpc;
import com.acme.campaigns.v1.MarketingCampaignQueryServiceGrpc;
import com.acme.campaigns.v1.PeekMarketingCampaignRequest;
import com.acme.contracts.v1.RejectRenewalRequest;
import com.acme.contracts.v1.Renewal;
import com.acme.contracts.v1.RenewalApprovalServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ActivatePolicyRequest;
import com.acme.insurance.v1.PolicyLifecycleServiceGrpc;

/** Reads acme.analytics.v1.AnalyticsEventQueryService/SummarizeAnalyticsEvents and hands what it keeps to the handoff of its kind. */
final class HandOffAnalyticsEventsId {
    private HandOffAnalyticsEventsId() {}

    /** What the job keeps of each SummarizeAnalyticsEvents response. */
    record Fields(String reportId, String downloadUri, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void write(Fields snapshot);
    }

    /** Hands snapshots to acme.contracts.v1.RenewalApprovalService. */
    static final class RenewalApprovalHandoff implements Handoff {
        private final RenewalApprovalServiceGrpc.RenewalApprovalServiceBlockingStub stub;

        RenewalApprovalHandoff(ChannelRegistry channels) {
            this.stub = RenewalApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.RenewalApprovalService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.rejectRenewal(RejectRenewalRequest.newBuilder()
                    .setRenewal(Renewal.newBuilder().setTitle(snapshot.downloadUri()))
                    .setDetails(RejectRenewalRequest.Details.newBuilder().setApproverEmail(snapshot.correlationId()))
                    .setReason(snapshot.reportId())
                    .build());
        }
    }

    /** Sends snapshots to acme.insurance.v1.PolicyLifecycleService. */
    static final class PolicyLifecycleHandoff implements Handoff {
        private final PolicyLifecycleServiceGrpc.PolicyLifecycleServiceBlockingStub stub;

        PolicyLifecycleHandoff(ChannelRegistry channels) {
            this.stub = PolicyLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyLifecycleService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.activatePolicy(ActivatePolicyRequest.newBuilder()
                    .setPolicyId(snapshot.correlationId())
                    .setDetails(ActivatePolicyRequest.Details.newBuilder().setReasonCode(snapshot.reportId()))
                    .setReason(snapshot.downloadUri())
                    .build());
        }
    }

    /** Sends snapshots to acme.campaigns.v1.MarketingCampaignQueryService. */
    static final class MarketingCampaignQueryHandoff implements Handoff {
        private final MarketingCampaignQueryServiceGrpc.MarketingCampaignQueryServiceBlockingStub stub;

        MarketingCampaignQueryHandoff(ChannelRegistry channels) {
            this.stub = MarketingCampaignQueryServiceGrpc.newBlockingStub(channels.lookup("acme.campaigns.v1.MarketingCampaignQueryService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.peekMarketingCampaign(PeekMarketingCampaignRequest.newBuilder()
                    .setMarketingCampaignId(snapshot.reportId())
                    .build());
        }
    }

    /** Writes snapshots to acme.budgeting.v1.ForecastCalculationService. */
    static final class ForecastCalculationHandoff implements Handoff {
        private final ForecastCalculationServiceGrpc.ForecastCalculationServiceBlockingStub stub;

        ForecastCalculationHandoff(ChannelRegistry channels) {
            this.stub = ForecastCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastCalculationService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.estimateForecast(EstimateForecastRequest.newBuilder()
                    .setForecast(Forecast.newBuilder().setNotes(snapshot.downloadUri()))
                    .setReason(snapshot.reportId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = AnalyticsEventQueryServiceGrpc.newBlockingStub(channels.lookup("acme.analytics.v1.AnalyticsEventQueryService"));
        var reply = origin.summarizeAnalyticsEvents(SummarizeAnalyticsEventsRequest.newBuilder().setAnalyticsEventId("nightly-hand-off-analytics-events-id").build());
        Fields snapshot = new Fields(
                reply.getReportId(),
                reply.getDownloadUri(),
                reply.getResult().getCorrelationId());
        handHandOffAnalyticsEventsId("marketing-campaign-query", snapshot, channels);
    }

    /** Hands a snapshot to the handoff of its kind. */
    static void handHandOffAnalyticsEventsId(String kind, Fields snapshot, ChannelRegistry channels) {
        Handoff handoff = switch (kind) {
            case "renewal-approval" -> new RenewalApprovalHandoff(channels);
            case "policy-lifecycle" -> new PolicyLifecycleHandoff(channels);
            case "marketing-campaign-query" -> new MarketingCampaignQueryHandoff(channels);
            case "forecast-calculation" -> new ForecastCalculationHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        handoff.write(snapshot);
    }
}
