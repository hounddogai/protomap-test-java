package com.acme.finance.closeops.journal.mapping;

public record MinimumJournalSummaryAdjuster(double minimum) implements JournalSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(JournalSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
