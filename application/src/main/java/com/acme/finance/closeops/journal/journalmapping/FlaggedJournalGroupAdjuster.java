package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.flags.Registry;

public record FlaggedJournalGroupAdjuster(Registry flags, String flag, double percent) implements JournalGroupModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(JournalGroup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
