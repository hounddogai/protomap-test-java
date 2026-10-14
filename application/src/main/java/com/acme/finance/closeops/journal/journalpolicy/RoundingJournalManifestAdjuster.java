package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalManifestAdjuster(double step) implements JournalManifestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
