package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalSpendLimitBatchAdjuster(double step) implements SeasonalSpendLimitBatchModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalSpendLimitBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
