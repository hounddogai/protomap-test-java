package com.acme.finance.fpna.planversion.variance;

public record CapPlanVersionOverrideAdjuster(double cap) implements PlanVersionOverrideModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionOverride item, double value) {
        return Math.min(value, cap);
    }
}
