package com.acme.finance.fpna.planversion.tier;

public record PercentPlanVersionMilestoneAdjuster(double percent) implements PlanVersionMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PlanVersionMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
