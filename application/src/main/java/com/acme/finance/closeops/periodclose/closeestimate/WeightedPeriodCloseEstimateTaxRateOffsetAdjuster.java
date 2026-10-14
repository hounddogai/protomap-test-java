package com.acme.finance.closeops.periodclose.closeestimate;

public record WeightedPeriodCloseEstimateTaxRateOffsetAdjuster(
        double weight) implements WeightedPeriodCloseEstimateStep {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(WeightedPeriodCloseEstimate item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
