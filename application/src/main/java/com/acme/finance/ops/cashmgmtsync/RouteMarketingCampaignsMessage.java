package com.acme.finance.ops.cashmgmtsync;

import com.acme.campaigns.v1.BrowseMarketingCampaignsRequest;
import com.acme.campaigns.v1.MarketingCampaignQueryServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ExplainPolicyCalculationRequest;
import com.acme.insurance.v1.Policy;
import com.acme.insurance.v1.PolicyCalculationServiceGrpc;
import com.acme.payroll.v1.DeductionApprovalServiceGrpc;
import com.acme.payroll.v1.RejectDeductionRequest;

/** Reads acme.campaigns.v1.MarketingCampaignQueryService/BrowseMarketingCampaigns and hands what it keeps to the handoff of its kind. */
final class RouteMarketingCampaignsMessage {
    private RouteMarketingCampaignsMessage() {}

    /** What the job keeps of each BrowseMarketingCampaigns response. */
    record Extract(String message, String status) {}

    /** Hands each row on, after noting it. */
    abstract static class Handoff {
        final void push(Extract row) {
            System.out.println("handing off " + row.message());
            perform(row);
        }

        protected abstract void perform(Extract row);
    }

    /** Sends rows to acme.insurance.v1.PolicyCalculationService. */
    static final class PolicyCalculationHandoff extends Handoff {
        private final PolicyCalculationServiceGrpc.PolicyCalculationServiceBlockingStub stub;

        PolicyCalculationHandoff(ChannelRegistry channels) {
            this.stub = PolicyCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyCalculationService"));
        }

        @Override
        protected void perform(Extract row) {
            stub.explainPolicyCalculation(ExplainPolicyCalculationRequest.newBuilder()
                    .setPolicy(Policy.newBuilder().setCurrencyCode(row.message()))
                    .build());
        }
    }

    /** Passes rows to acme.payroll.v1.DeductionApprovalService. */
    static final class DeductionApprovalHandoff extends Handoff {
        private final DeductionApprovalServiceGrpc.DeductionApprovalServiceBlockingStub stub;

        DeductionApprovalHandoff(ChannelRegistry channels) {
            this.stub = DeductionApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionApprovalService"));
        }

        @Override
        protected void perform(Extract row) {
            stub.rejectDeduction(RejectDeductionRequest.newBuilder()
                    .setDetails(RejectDeductionRequest.Details.newBuilder().setComment(row.message()))
                    .setDeductionId(row.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = MarketingCampaignQueryServiceGrpc.newBlockingStub(channels.lookup("acme.campaigns.v1.MarketingCampaignQueryService"));
        var got = upstream.browseMarketingCampaigns(BrowseMarketingCampaignsRequest.newBuilder().setOrderBy("current-route-marketing-campaigns-message").build());
        Extract row = new Extract(got.getResult().getMessage(), Text.normalize(got.getResult().getStatus()));
        Handoff handoff = new DeductionApprovalHandoff(channels);
        handoff.push(row);
    }
}
