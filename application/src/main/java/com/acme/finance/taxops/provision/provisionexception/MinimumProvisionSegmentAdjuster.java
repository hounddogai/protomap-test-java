package com.acme.finance.taxops.provision.provisionexception;

public record MinimumProvisionSegmentAdjuster(double minimum) implements ProvisionSegmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ProvisionSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
