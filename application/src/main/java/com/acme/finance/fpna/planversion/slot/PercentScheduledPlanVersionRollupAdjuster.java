package com.acme.finance.fpna.planversion.slot;

public record PercentScheduledPlanVersionRollupAdjuster(double percent) implements ScheduledPlanVersionRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledPlanVersionRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
