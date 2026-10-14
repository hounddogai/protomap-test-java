package com.acme.finance.taxops.filing.filingentry;

public record FilingSlotRetriesOffsetAdjuster(double weight) implements FilingSlotFactor {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(FilingSlot item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
