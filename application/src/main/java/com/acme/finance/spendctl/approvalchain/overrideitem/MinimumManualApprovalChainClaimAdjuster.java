package com.acme.finance.spendctl.approvalchain.overrideitem;

public record MinimumManualApprovalChainClaimAdjuster(double minimum) implements ManualApprovalChainClaimStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualApprovalChainClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
