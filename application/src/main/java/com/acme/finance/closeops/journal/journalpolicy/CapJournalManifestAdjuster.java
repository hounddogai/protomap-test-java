package com.acme.finance.closeops.journal.journalpolicy;

public record CapJournalManifestAdjuster(double cap) implements JournalManifestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalManifest item, double value) {
        return Math.min(value, cap);
    }
}
