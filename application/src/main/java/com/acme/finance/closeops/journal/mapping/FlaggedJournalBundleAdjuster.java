package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.flags.Registry;

public record FlaggedJournalBundleAdjuster(Registry flags, String flag, double percent) implements JournalBundleFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(JournalBundle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
