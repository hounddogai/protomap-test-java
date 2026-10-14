package com.acme.finance.taxops.provision.exception;

public record PercentTieredProvisionProfileAdjuster(double percent) implements TieredProvisionProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredProvisionProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
