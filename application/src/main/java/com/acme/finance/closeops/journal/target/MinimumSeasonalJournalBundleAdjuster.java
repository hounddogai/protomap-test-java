package com.acme.finance.closeops.journal.target;

public record MinimumSeasonalJournalBundleAdjuster(double minimum) implements SeasonalJournalBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalJournalBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
