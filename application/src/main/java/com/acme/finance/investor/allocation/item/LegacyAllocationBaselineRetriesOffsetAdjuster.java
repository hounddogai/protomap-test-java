package com.acme.finance.investor.allocation.item;

public record LegacyAllocationBaselineRetriesOffsetAdjuster(double weight) implements LegacyAllocationBaselineModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(LegacyAllocationBaseline item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
