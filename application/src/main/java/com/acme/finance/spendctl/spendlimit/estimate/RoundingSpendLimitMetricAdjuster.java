package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitMetricAdjuster(double step) implements SpendLimitMetricStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
