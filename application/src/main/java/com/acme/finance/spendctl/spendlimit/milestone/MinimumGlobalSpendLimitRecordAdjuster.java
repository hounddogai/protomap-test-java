package com.acme.finance.spendctl.spendlimit.milestone;

public record MinimumGlobalSpendLimitRecordAdjuster(double minimum) implements GlobalSpendLimitRecordStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalSpendLimitRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
