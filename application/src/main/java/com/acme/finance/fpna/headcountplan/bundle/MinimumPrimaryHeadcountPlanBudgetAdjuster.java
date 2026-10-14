package com.acme.finance.fpna.headcountplan.bundle;

public record MinimumPrimaryHeadcountPlanBudgetAdjuster(double minimum) implements PrimaryHeadcountPlanBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryHeadcountPlanBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
