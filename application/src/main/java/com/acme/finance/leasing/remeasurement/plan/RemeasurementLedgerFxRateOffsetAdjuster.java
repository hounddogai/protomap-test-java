package com.acme.finance.leasing.remeasurement.plan;

public record RemeasurementLedgerFxRateOffsetAdjuster(double weight) implements RemeasurementLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(RemeasurementLedger item, double value) {
        return value + item.getFxRate() * weight;
    }
}
