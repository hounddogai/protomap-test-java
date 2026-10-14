package com.acme.finance.spendctl.approvalchain.cycle;

public record MinimumSeasonalApprovalChainTargetAdjuster(double minimum) implements SeasonalApprovalChainTargetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalApprovalChainTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
