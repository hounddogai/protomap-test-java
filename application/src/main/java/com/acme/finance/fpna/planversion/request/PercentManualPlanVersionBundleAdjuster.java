package com.acme.finance.fpna.planversion.request;

public record PercentManualPlanVersionBundleAdjuster(double percent) implements ManualPlanVersionBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualPlanVersionBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
