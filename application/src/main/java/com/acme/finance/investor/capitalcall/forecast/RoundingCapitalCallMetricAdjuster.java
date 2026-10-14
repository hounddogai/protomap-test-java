package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallMetricAdjuster(double step) implements CapitalCallMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
