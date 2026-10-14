package com.acme.finance.investor.allocation.assignment;

public record AllocationBundleScoreOffsetAdjuster(double weight) implements AllocationBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(AllocationBundle item, double value) {
        return value + item.getScore() * weight;
    }
}
