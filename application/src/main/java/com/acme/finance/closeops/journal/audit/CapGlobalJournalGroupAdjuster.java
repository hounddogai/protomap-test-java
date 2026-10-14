package com.acme.finance.closeops.journal.audit;

public record CapGlobalJournalGroupAdjuster(double cap) implements GlobalJournalGroupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalJournalGroup item, double value) {
        return Math.min(value, cap);
    }
}
