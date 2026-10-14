package com.acme.finance.investor.distribution.assignment;

public record PrimaryDistributionTargetMarginOffsetAdjuster(double weight) implements PrimaryDistributionTargetStep {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(PrimaryDistributionTarget item, double value) {
        return value + item.getMargin() * weight;
    }
}
