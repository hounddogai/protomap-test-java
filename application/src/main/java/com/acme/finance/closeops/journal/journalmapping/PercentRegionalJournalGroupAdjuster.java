package com.acme.finance.closeops.journal.journalmapping;

public record PercentRegionalJournalGroupAdjuster(double percent) implements RegionalJournalGroupModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalJournalGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
