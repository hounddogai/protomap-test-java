package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionMilestoneAdjuster(double step) implements PlanVersionMilestoneModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
