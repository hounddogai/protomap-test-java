package com.acme.finance.closeops.journal.score;

public record MinimumJournalScoreAdjuster(double minimum) implements JournalScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(JournalScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
