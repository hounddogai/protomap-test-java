package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualRemeasurementLedgerAdjuster(double step) implements ManualRemeasurementLedgerFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualRemeasurementLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
