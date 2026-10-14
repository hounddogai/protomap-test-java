package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantMetricAdjuster(double step) implements CovenantMetricStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
