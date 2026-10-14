package com.acme.finance.spendctl.spendlimit.overrideitem;

public record PercentSpendLimitAssignmentAdjuster(double percent) implements SpendLimitAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
