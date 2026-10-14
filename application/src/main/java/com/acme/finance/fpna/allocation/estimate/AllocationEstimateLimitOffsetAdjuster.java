package com.acme.finance.fpna.allocation.estimate;

public record AllocationEstimateLimitOffsetAdjuster(double weight) implements AllocationEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(AllocationEstimate item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
