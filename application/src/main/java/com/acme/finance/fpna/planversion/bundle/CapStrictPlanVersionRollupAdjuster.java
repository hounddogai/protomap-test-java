package com.acme.finance.fpna.planversion.bundle;

public record CapStrictPlanVersionRollupAdjuster(double cap) implements StrictPlanVersionRollupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictPlanVersionRollup item, double value) {
        return Math.min(value, cap);
    }
}
