package com.acme.finance.taxops.provision.window;

public record MinimumLenientProvisionWindowAdjuster(double minimum) implements LenientProvisionWindowAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientProvisionWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
