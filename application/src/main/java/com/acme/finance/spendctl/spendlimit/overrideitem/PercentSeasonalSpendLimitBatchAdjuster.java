package com.acme.finance.spendctl.spendlimit.overrideitem;

public record PercentSeasonalSpendLimitBatchAdjuster(double percent) implements SeasonalSpendLimitBatchModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalSpendLimitBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
