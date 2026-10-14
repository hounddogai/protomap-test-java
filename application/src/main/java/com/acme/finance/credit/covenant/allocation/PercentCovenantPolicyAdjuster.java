package com.acme.finance.credit.covenant.allocation;

public record PercentCovenantPolicyAdjuster(double percent) implements CovenantPolicyFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
