package com.acme.finance.fpna.planversion.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackPlanVersionVarianceAdjuster(double step) implements FallbackPlanVersionVarianceFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackPlanVersionVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
