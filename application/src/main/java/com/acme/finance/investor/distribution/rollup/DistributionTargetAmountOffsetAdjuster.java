package com.acme.finance.investor.distribution.rollup;

public record DistributionTargetAmountOffsetAdjuster(double weight) implements DistributionTargetStep {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(DistributionTarget item, double value) {
        return value + item.getAmount() * weight;
    }
}
