package com.acme.finance.fpna.planversion.request;

public record CapManualPlanVersionBundleAdjuster(double cap) implements ManualPlanVersionBundleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualPlanVersionBundle item, double value) {
        return Math.min(value, cap);
    }
}
