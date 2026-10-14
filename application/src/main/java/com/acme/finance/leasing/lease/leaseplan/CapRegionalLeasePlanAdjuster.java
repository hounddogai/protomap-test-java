package com.acme.finance.leasing.lease.leaseplan;

public record CapRegionalLeasePlanAdjuster(double cap) implements RegionalLeasePlanStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalLeasePlan item, double value) {
        return Math.min(value, cap);
    }
}
