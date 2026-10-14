package com.acme.finance.taxops.provision.checkpoint;

public record MinimumLenientProvisionTierAdjuster(double minimum) implements LenientProvisionTierFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientProvisionTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
