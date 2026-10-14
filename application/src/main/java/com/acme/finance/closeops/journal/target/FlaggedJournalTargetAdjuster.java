package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.flags.Registry;

public record FlaggedJournalTargetAdjuster(
        Registry flags,
        String flag,
        double percent) implements JournalTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(JournalTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
