package com.acme.finance.fpna.headcountplan.forecast;

public record MinimumHeadcountPlanBudgetAdjuster(double minimum) implements HeadcountPlanBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(HeadcountPlanBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
