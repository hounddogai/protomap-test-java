package com.acme.finance.spendctl.approvalchain.overrideitem;

public record MinimumWeightedApprovalChainClaimAdjuster(double minimum) implements WeightedApprovalChainClaimFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedApprovalChainClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
