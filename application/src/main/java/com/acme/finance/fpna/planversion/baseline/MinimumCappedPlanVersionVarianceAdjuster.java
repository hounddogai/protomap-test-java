package com.acme.finance.fpna.planversion.baseline;

public record MinimumCappedPlanVersionVarianceAdjuster(double minimum) implements CappedPlanVersionVarianceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedPlanVersionVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
