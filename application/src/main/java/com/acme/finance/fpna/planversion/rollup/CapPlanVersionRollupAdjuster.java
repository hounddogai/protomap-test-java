package com.acme.finance.fpna.planversion.rollup;

public record CapPlanVersionRollupAdjuster(double cap) implements PlanVersionRollupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionRollup item, double value) {
        return Math.min(value, cap);
    }
}
