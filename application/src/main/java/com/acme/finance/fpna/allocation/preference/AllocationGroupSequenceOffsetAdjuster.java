package com.acme.finance.fpna.allocation.preference;

public record AllocationGroupSequenceOffsetAdjuster(double weight) implements AllocationGroupStep {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(AllocationGroup item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
