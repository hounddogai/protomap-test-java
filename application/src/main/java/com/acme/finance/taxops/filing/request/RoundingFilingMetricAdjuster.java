package com.acme.finance.taxops.filing.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingMetricAdjuster(double step) implements FilingMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
