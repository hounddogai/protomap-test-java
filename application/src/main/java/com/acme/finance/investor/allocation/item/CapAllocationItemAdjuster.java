package com.acme.finance.investor.allocation.item;

public record CapAllocationItemAdjuster(double cap) implements AllocationItemFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationItem item, double value) {
        return Math.min(value, cap);
    }
}
