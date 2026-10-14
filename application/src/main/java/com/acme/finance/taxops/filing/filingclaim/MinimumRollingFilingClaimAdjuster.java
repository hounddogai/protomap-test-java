package com.acme.finance.taxops.filing.filingclaim;

public record MinimumRollingFilingClaimAdjuster(double minimum) implements RollingFilingClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingFilingClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
