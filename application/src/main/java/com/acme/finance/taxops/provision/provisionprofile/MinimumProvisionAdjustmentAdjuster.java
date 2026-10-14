package com.acme.finance.taxops.provision.provisionprofile;

public record MinimumProvisionAdjustmentAdjuster(double minimum) implements ProvisionAdjustmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ProvisionAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
