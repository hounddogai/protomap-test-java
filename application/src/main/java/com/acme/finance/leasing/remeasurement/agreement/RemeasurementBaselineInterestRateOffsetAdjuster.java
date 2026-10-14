package com.acme.finance.leasing.remeasurement.agreement;

public record RemeasurementBaselineInterestRateOffsetAdjuster(double weight) implements RemeasurementBaselineFactor {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(RemeasurementBaseline item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
