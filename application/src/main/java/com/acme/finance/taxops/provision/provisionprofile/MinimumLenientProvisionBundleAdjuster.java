package com.acme.finance.taxops.provision.provisionprofile;

public record MinimumLenientProvisionBundleAdjuster(double minimum) implements LenientProvisionBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientProvisionBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
