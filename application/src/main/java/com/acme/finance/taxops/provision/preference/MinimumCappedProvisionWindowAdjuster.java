package com.acme.finance.taxops.provision.preference;

public record MinimumCappedProvisionWindowAdjuster(double minimum) implements CappedProvisionWindowAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedProvisionWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
