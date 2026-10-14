package com.acme.finance.leasing.remeasurement.plan;

public record LenientRemeasurementLedgerRateOffsetAdjuster(double weight) implements LenientRemeasurementLedgerFactor {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(LenientRemeasurementLedger item, double value) {
        return value + item.getRate() * weight;
    }
}
