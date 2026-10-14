package com.acme.finance.fpna.planversion.slot;

public record CapScheduledPlanVersionRollupAdjuster(double cap) implements ScheduledPlanVersionRollupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledPlanVersionRollup item, double value) {
        return Math.min(value, cap);
    }
}
