package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalJournalBundleAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalJournalBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalJournalBundle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
