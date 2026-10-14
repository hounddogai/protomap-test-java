package com.acme.finance.leasing.lease.leaseplan;

public record PercentRegionalLeasePlanAdjuster(double percent) implements RegionalLeasePlanStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalLeasePlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
