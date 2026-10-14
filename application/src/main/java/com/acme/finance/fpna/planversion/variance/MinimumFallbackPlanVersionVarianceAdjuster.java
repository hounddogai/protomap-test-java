package com.acme.finance.fpna.planversion.variance;

public record MinimumFallbackPlanVersionVarianceAdjuster(double minimum) implements FallbackPlanVersionVarianceFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackPlanVersionVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
