package com.acme.finance.closeops.journal.target;

public record CapJournalTargetAdjuster(double cap) implements JournalTargetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalTarget item, double value) {
        return Math.min(value, cap);
    }
}
