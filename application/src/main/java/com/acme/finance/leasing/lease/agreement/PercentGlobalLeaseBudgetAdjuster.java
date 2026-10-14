package com.acme.finance.leasing.lease.agreement;

public record PercentGlobalLeaseBudgetAdjuster(double percent) implements GlobalLeaseBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalLeaseBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
