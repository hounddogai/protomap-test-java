package com.acme.finance.credit.covenant.rollup;

public record PercentCovenantPlanAdjuster(double percent) implements CovenantPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
