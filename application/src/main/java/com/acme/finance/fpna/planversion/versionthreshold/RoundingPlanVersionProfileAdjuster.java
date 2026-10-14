package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionProfileAdjuster(double step) implements PlanVersionProfileModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
