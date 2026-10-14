package com.acme.finance.credit.exposure.policy;

public record CapManualExposurePolicyAdjuster(double cap) implements ManualExposurePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualExposurePolicy item, double value) {
        return Math.min(value, cap);
    }
}
