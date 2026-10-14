package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalSpendLimitMetricAdjuster(double step) implements GlobalSpendLimitMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalSpendLimitMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
