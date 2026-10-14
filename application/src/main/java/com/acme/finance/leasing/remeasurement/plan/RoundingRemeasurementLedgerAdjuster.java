package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementLedgerAdjuster(double step) implements RemeasurementLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
