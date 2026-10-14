package com.acme.finance.closeops.consolidation.segment;

public record PendingConsolidationAllocationRevisionOffsetAdjuster(
        double weight) implements PendingConsolidationAllocationStep {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(PendingConsolidationAllocation item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
