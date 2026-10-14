package com.acme.finance.fpna.planversion.tier;

public record MinimumPlanVersionMilestoneAdjuster(double minimum) implements PlanVersionMilestoneModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PlanVersionMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
