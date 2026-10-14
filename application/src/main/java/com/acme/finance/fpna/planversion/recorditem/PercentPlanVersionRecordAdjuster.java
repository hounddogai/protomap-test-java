package com.acme.finance.fpna.planversion.recorditem;

public record PercentPlanVersionRecordAdjuster(double percent) implements PlanVersionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PlanVersionRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
