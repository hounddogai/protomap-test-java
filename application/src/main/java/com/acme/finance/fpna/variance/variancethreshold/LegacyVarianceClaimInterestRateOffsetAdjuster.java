package com.acme.finance.fpna.variance.variancethreshold;

public record LegacyVarianceClaimInterestRateOffsetAdjuster(double weight) implements LegacyVarianceClaimFactor {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(LegacyVarianceClaim item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
