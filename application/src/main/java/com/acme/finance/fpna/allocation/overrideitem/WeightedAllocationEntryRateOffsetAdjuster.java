package com.acme.finance.fpna.allocation.overrideitem;

public record WeightedAllocationEntryRateOffsetAdjuster(double weight) implements WeightedAllocationEntryStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(WeightedAllocationEntry item, double value) {
        return value + item.getRate() * weight;
    }
}
