package com.acme.finance.closeops.journal.journalforecast;

public record CapJournalEstimateAdjuster(double cap) implements JournalEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalEstimate item, double value) {
        return Math.min(value, cap);
    }
}
