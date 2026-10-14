package com.acme.finance.closeops.journal.journalpolicy;

public record MinimumJournalManifestAdjuster(double minimum) implements JournalManifestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(JournalManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
