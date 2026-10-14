package com.acme.finance.fpna.planversion.baseline;

public record CapPlanVersionBaselineAdjuster(double cap) implements PlanVersionBaselineStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionBaseline item, double value) {
        return Math.min(value, cap);
    }
}
