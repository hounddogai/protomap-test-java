package com.acme.finance.investor.distribution.allocation;

public record RollingDistributionVarianceRevisionOffsetAdjuster(
        double weight) implements RollingDistributionVarianceModifier {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(RollingDistributionVariance item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
