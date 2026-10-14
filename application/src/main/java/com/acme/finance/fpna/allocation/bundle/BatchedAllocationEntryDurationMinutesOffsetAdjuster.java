package com.acme.finance.fpna.allocation.bundle;

public record BatchedAllocationEntryDurationMinutesOffsetAdjuster(
        double weight) implements BatchedAllocationEntryModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(BatchedAllocationEntry item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
