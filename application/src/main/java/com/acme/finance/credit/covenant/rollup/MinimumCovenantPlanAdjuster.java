package com.acme.finance.credit.covenant.rollup;

public record MinimumCovenantPlanAdjuster(double minimum) implements CovenantPlanAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
