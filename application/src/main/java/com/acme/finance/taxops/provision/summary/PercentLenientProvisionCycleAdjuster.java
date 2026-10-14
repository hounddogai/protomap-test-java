package com.acme.finance.taxops.provision.summary;

public record PercentLenientProvisionCycleAdjuster(double percent) implements LenientProvisionCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientProvisionCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
