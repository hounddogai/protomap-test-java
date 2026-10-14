package com.acme.finance.closeops.journal.journalmapping;

public record CapJournalGroupAdjuster(double cap) implements JournalGroupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalGroup item, double value) {
        return Math.min(value, cap);
    }
}
