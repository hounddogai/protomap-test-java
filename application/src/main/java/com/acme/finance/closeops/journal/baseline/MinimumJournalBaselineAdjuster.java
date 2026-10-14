package com.acme.finance.closeops.journal.baseline;

public record MinimumJournalBaselineAdjuster(double minimum) implements JournalBaselineModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(JournalBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
