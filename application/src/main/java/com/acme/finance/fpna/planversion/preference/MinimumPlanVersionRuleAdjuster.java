package com.acme.finance.fpna.planversion.preference;

public record MinimumPlanVersionRuleAdjuster(double minimum) implements PlanVersionRuleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
