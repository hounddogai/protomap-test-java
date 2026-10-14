package com.acme.finance.leasing.lease.leaseplan;

public record MinimumRegionalLeasePlanAdjuster(double minimum) implements RegionalLeasePlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalLeasePlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
