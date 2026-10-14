package com.acme.finance.closeops.journal.forecast;

public record MinimumDefaultJournalBundleAdjuster(double minimum) implements DefaultJournalBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultJournalBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
