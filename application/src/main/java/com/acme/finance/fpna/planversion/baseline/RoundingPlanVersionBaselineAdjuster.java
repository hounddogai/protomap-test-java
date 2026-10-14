package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionBaselineAdjuster(double step) implements PlanVersionBaselineStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
