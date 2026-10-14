package com.acme.finance.investor.allocation.metric;

public record PercentRegionalAllocationItemAdjuster(double percent) implements RegionalAllocationItemStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalAllocationItem item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
