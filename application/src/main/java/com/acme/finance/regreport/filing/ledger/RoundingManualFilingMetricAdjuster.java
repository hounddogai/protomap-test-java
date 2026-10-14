package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualFilingMetricAdjuster(double step) implements ManualFilingMetricModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualFilingMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
