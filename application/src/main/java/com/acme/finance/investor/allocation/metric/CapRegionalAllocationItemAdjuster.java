package com.acme.finance.investor.allocation.metric;

public record CapRegionalAllocationItemAdjuster(double cap) implements RegionalAllocationItemStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalAllocationItem item, double value) {
        return Math.min(value, cap);
    }
}
