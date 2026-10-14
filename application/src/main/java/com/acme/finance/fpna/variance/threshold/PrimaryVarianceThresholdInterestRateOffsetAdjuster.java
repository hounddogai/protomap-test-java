package com.acme.finance.fpna.variance.threshold;

public record PrimaryVarianceThresholdInterestRateOffsetAdjuster(
        double weight) implements PrimaryVarianceThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(PrimaryVarianceThreshold item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
