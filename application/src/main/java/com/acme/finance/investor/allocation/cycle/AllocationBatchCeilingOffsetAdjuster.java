package com.acme.finance.investor.allocation.cycle;

public record AllocationBatchCeilingOffsetAdjuster(double weight) implements AllocationBatchFactor {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(AllocationBatch item, double value) {
        return value + item.getCeiling() * weight;
    }
}
