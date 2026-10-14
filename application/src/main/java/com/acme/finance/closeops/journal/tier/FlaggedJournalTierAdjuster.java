package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.flags.Registry;

public record FlaggedJournalTierAdjuster(Registry flags, String flag, double percent) implements JournalTierModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(JournalTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
