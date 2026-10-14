package com.acme.finance.investor.allocation.item;

public record AllocationItemEndsAtOffsetAdjuster(double weight) implements AllocationItemFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(AllocationItem item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
