package com.acme.finance.closeops.journal.threshold;

public record MinimumLenientJournalThresholdAdjuster(double minimum) implements LenientJournalThresholdFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientJournalThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
