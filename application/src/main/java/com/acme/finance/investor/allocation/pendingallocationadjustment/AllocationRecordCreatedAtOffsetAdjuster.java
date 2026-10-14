package com.acme.finance.investor.allocation.pendingallocationadjustment;

public record AllocationRecordCreatedAtOffsetAdjuster(double weight) implements AllocationRecordStep {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(AllocationRecord item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
