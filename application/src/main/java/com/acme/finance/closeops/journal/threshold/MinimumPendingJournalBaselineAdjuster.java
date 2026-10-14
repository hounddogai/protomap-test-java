package com.acme.finance.closeops.journal.threshold;

public record MinimumPendingJournalBaselineAdjuster(double minimum) implements PendingJournalBaselineModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingJournalBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
