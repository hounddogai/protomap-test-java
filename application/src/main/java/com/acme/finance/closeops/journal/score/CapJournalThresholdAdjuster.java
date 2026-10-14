package com.acme.finance.closeops.journal.score;

public record CapJournalThresholdAdjuster(double cap) implements JournalThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalThreshold item, double value) {
        return Math.min(value, cap);
    }
}
