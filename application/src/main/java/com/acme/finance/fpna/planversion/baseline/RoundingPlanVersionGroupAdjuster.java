package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionGroupAdjuster(double step) implements PlanVersionGroupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
