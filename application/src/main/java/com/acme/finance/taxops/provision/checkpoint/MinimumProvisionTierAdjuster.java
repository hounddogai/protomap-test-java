package com.acme.finance.taxops.provision.checkpoint;

public record MinimumProvisionTierAdjuster(double minimum) implements ProvisionTierAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ProvisionTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
