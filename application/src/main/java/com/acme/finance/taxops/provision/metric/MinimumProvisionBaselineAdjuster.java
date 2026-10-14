package com.acme.finance.taxops.provision.metric;

public record MinimumProvisionBaselineAdjuster(double minimum) implements ProvisionBaselineModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ProvisionBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
