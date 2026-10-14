package com.acme.finance.taxops.provision.provisionprofile;

public record PercentLenientProvisionBundleAdjuster(double percent) implements LenientProvisionBundleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientProvisionBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
