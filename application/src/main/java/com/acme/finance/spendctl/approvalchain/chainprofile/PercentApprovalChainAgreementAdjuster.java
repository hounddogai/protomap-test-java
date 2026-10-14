package com.acme.finance.spendctl.approvalchain.chainprofile;

public record PercentApprovalChainAgreementAdjuster(double percent) implements ApprovalChainAgreementStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
