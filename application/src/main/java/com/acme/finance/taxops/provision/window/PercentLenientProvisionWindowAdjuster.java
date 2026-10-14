package com.acme.finance.taxops.provision.window;

public record PercentLenientProvisionWindowAdjuster(double percent) implements LenientProvisionWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientProvisionWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
