package com.acme.finance.taxops.provision.digest;

public record MinimumProvisionDigestAdjuster(double minimum) implements ProvisionDigestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ProvisionDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
