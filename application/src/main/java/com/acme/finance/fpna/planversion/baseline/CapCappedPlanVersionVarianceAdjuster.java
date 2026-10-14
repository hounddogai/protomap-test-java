package com.acme.finance.fpna.planversion.baseline;

public record CapCappedPlanVersionVarianceAdjuster(double cap) implements CappedPlanVersionVarianceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedPlanVersionVariance item, double value) {
        return Math.min(value, cap);
    }
}
