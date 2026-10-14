package com.acme.finance.closeops.journal.forecast;

public record CapDefaultJournalBundleAdjuster(double cap) implements DefaultJournalBundleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultJournalBundle item, double value) {
        return Math.min(value, cap);
    }
}
