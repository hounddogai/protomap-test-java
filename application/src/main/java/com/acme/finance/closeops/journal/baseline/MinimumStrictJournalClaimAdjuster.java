package com.acme.finance.closeops.journal.baseline;

public record MinimumStrictJournalClaimAdjuster(double minimum) implements StrictJournalClaimAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictJournalClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
