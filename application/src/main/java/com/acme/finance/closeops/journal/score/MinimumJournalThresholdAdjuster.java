package com.acme.finance.closeops.journal.score;

public record MinimumJournalThresholdAdjuster(double minimum) implements JournalThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(JournalThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
