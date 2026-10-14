package com.acme.finance.fpna.variance.profile;

public record PendingVariancePolicyInterestRateOffsetAdjuster(double weight) implements PendingVariancePolicyFactor {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(PendingVariancePolicy item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
