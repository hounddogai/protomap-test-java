package com.acme.finance.investor.allocation.entry;

public record AllocationEntryRetriesOffsetAdjuster(double weight) implements AllocationEntryAdjuster {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(AllocationEntry item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
