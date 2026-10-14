package com.acme.finance.leasing.renewal.draft;

public record MinimumRegionalRenewalAssignmentAdjuster(double minimum) implements RegionalRenewalAssignmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalRenewalAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
