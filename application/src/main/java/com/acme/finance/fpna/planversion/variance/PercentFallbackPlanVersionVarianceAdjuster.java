package com.acme.finance.fpna.planversion.variance;

public record PercentFallbackPlanVersionVarianceAdjuster(double percent) implements FallbackPlanVersionVarianceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackPlanVersionVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
