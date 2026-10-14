package com.acme.finance.fpna.planversion.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionVarianceAdjuster(double step) implements PlanVersionVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
