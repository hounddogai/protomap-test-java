package com.acme.finance.leasing.renewal.claim;

public record MinimumRenewalClaimAdjuster(double minimum) implements RenewalClaimStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
