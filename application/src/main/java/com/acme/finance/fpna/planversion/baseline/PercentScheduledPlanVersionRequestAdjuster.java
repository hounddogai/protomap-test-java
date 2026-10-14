package com.acme.finance.fpna.planversion.baseline;

public record PercentScheduledPlanVersionRequestAdjuster(double percent) implements ScheduledPlanVersionRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledPlanVersionRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
