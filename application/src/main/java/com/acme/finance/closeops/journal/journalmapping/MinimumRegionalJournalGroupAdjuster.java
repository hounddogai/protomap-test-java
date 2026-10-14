package com.acme.finance.closeops.journal.journalmapping;

public record MinimumRegionalJournalGroupAdjuster(double minimum) implements RegionalJournalGroupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalJournalGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
