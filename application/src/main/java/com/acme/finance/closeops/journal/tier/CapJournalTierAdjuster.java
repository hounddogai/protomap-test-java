package com.acme.finance.closeops.journal.tier;

public record CapJournalTierAdjuster(double cap) implements JournalTierModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalTier item, double value) {
        return Math.min(value, cap);
    }
}
