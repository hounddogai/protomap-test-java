package com.acme.finance.leasing.remeasurement.plan;

public record CapLenientRemeasurementLedgerAdjuster(double cap) implements LenientRemeasurementLedgerFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientRemeasurementLedger item, double value) {
        return Math.min(value, cap);
    }
}
