package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnMetricAdjuster(double step) implements StatutoryReturnMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
