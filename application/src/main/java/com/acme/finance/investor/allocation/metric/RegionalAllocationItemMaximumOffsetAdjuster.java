package com.acme.finance.investor.allocation.metric;

public record RegionalAllocationItemMaximumOffsetAdjuster(double weight) implements RegionalAllocationItemStep {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(RegionalAllocationItem item, double value) {
        return value + item.getMaximum() * weight;
    }
}
