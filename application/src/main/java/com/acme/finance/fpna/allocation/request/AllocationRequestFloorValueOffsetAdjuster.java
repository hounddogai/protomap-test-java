package com.acme.finance.fpna.allocation.request;

public record AllocationRequestFloorValueOffsetAdjuster(double weight) implements AllocationRequestFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(AllocationRequest item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
