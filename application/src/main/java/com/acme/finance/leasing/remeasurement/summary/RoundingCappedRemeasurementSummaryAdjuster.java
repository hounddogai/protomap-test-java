package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedRemeasurementSummaryAdjuster(double step) implements CappedRemeasurementSummaryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedRemeasurementSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
