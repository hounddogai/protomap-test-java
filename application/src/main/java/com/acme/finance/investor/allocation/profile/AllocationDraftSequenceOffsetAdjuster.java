package com.acme.finance.investor.allocation.profile;

public record AllocationDraftSequenceOffsetAdjuster(double weight) implements AllocationDraftFactor {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(AllocationDraft item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
