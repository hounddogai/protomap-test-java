package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedJournalManifestAdjuster(
        Registry flags,
        String flag,
        double percent) implements JournalManifestFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(JournalManifest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
