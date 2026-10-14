package com.acme.finance.spendctl.spendlimit.overrideitem;

public record MinimumSeasonalSpendLimitBatchAdjuster(double minimum) implements SeasonalSpendLimitBatchModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalSpendLimitBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
