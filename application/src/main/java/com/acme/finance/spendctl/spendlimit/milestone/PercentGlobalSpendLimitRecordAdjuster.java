package com.acme.finance.spendctl.spendlimit.milestone;

public record PercentGlobalSpendLimitRecordAdjuster(double percent) implements GlobalSpendLimitRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalSpendLimitRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
