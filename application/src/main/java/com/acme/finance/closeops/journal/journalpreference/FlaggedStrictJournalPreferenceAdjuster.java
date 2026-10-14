package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictJournalPreferenceAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictJournalPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictJournalPreference item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
