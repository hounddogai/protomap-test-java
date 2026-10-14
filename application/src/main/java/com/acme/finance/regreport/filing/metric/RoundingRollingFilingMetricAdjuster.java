package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingFilingMetricAdjuster(double step) implements RollingFilingMetricAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingFilingMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
