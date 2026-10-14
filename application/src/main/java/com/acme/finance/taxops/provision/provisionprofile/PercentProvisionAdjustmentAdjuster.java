package com.acme.finance.taxops.provision.provisionprofile;

public record PercentProvisionAdjustmentAdjuster(double percent) implements ProvisionAdjustmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ProvisionAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
