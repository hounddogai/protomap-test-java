package com.acme.finance.credit.covenant.allocation;

public record PercentCovenantAllocationAdjuster(double percent) implements CovenantAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
