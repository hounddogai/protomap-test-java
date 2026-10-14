package com.acme.finance.credit.covenant.plan;

public record MinimumStrictCovenantPlanAdjuster(double minimum) implements StrictCovenantPlanModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictCovenantPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
