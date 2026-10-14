package com.acme.finance.closeops.journal.journalmapping;

public record CapRegionalJournalGroupAdjuster(double cap) implements RegionalJournalGroupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalJournalGroup item, double value) {
        return Math.min(value, cap);
    }
}
