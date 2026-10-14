package com.acme.finance.taxops.provision.exception;

public record MinimumRegionalProvisionExceptionAdjuster(double minimum) implements RegionalProvisionExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalProvisionException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
