package com.acme.finance.closeops.journal.forecast;

public record MinimumRollingJournalClaimAdjuster(double minimum) implements RollingJournalClaimFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingJournalClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
