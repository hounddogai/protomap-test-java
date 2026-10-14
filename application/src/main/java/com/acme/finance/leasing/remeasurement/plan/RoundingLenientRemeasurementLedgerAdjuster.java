package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientRemeasurementLedgerAdjuster(double step) implements LenientRemeasurementLedgerFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientRemeasurementLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
