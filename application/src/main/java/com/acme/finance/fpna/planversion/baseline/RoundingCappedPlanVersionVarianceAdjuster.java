package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedPlanVersionVarianceAdjuster(double step) implements CappedPlanVersionVarianceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedPlanVersionVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
