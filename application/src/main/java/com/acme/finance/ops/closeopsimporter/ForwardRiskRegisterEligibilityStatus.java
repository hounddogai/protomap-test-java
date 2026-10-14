package com.acme.finance.ops.closeopsimporter;

import com.acme.billing.v1.BillingAccount;
import com.acme.billing.v1.BillingAccountApprovalServiceGrpc;
import com.acme.billing.v1.RecallBillingAccountRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ClaimLifecycleServiceGrpc;
import com.acme.insurance.v1.ReinstateClaimRequest;
import com.acme.onboarding.v1.DeleteOnboardingPlanRequest;
import com.acme.onboarding.v1.OnboardingPlanServiceGrpc;
import com.acme.risk.v1.CheckRiskRegisterEligibilityRequest;
import com.acme.risk.v1.RiskRegisterValidationServiceGrpc;
import java.util.List;

/** Reads acme.risk.v1.RiskRegisterValidationService/CheckRiskRegisterEligibility and hands what it keeps to the writer of its kind. */
final class ForwardRiskRegisterEligibilityStatus {
    private ForwardRiskRegisterEligibilityStatus() {}

    /** What the job keeps of each CheckRiskRegisterEligibility response. */
    record Row(String status, String resultStatus, String name) {}

    /** Where the job hands each entry. */
    interface Writer {
        void push(Row entry);
    }

    /** Sends entries to acme.insurance.v1.ClaimLifecycleService. */
    static final class ClaimLifecycleWriter implements Writer {
        private final ClaimLifecycleServiceGrpc.ClaimLifecycleServiceBlockingStub stub;

        ClaimLifecycleWriter(ChannelRegistry channels) {
            this.stub = ClaimLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimLifecycleService"));
        }

        @Override
        public void push(Row entry) {
            stub.reinstateClaim(ReinstateClaimRequest.newBuilder()
                    .setDetails(ReinstateClaimRequest.Details.newBuilder().setReasonCode(entry.status()))
                    .setClaimId(entry.resultStatus())
                    .setReason(entry.name())
                    .build());
        }
    }

    /** Sends entries to acme.onboarding.v1.OnboardingPlanService. */
    static final class OnboardingPlanWriter implements Writer {
        private final OnboardingPlanServiceGrpc.OnboardingPlanServiceBlockingStub stub;

        OnboardingPlanWriter(ChannelRegistry channels) {
            this.stub = OnboardingPlanServiceGrpc.newBlockingStub(channels.lookup("acme.onboarding.v1.OnboardingPlanService"));
        }

        @Override
        public void push(Row entry) {
            stub.deleteOnboardingPlan(DeleteOnboardingPlanRequest.newBuilder()
                    .setReason(entry.resultStatus())
                    .setOnboardingPlanId(entry.status())
                    .setEtag(entry.name())
                    .build());
        }
    }

    /** Sends entries to acme.billing.v1.BillingAccountApprovalService. */
    static final class BillingAccountApprovalWriter implements Writer {
        private final BillingAccountApprovalServiceGrpc.BillingAccountApprovalServiceBlockingStub stub;

        BillingAccountApprovalWriter(ChannelRegistry channels) {
            this.stub = BillingAccountApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountApprovalService"));
        }

        @Override
        public void push(Row entry) {
            stub.recallBillingAccount(RecallBillingAccountRequest.newBuilder()
                    .setBillingAccount(BillingAccount.newBuilder().setBillingAccountId(entry.name()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = RiskRegisterValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskRegisterValidationService"));
        var response = upstream.checkRiskRegisterEligibility(CheckRiskRegisterEligibilityRequest.newBuilder().setRiskRegisterId("primary-forward-risk-register-eligibility-status").build());
        Row entry = new Row(
                response.getOutcome().getStatus(),
                Text.normalize(response.getResult().getStatus()),
                response.getRiskRegister().getName());
        for (Writer writer : List.of(
                new ClaimLifecycleWriter(channels),
                new OnboardingPlanWriter(channels),
                new BillingAccountApprovalWriter(channels))) {
            writer.push(entry);
        }
    }
}
