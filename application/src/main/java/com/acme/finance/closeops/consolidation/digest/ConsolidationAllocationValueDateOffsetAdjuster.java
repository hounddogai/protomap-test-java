package com.acme.finance.closeops.consolidation.digest;

public record ConsolidationAllocationValueDateOffsetAdjuster(double weight) implements ConsolidationAllocationStep {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(ConsolidationAllocation item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
