package com.acme.finance.leasing.renewal.draft;

public record MinimumDefaultRenewalAssignmentAdjuster(double minimum) implements DefaultRenewalAssignmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultRenewalAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
