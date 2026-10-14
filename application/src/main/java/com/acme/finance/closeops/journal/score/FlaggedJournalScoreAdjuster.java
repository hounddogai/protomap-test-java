package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.flags.Registry;

public record FlaggedJournalScoreAdjuster(Registry flags, String flag, double percent) implements JournalScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(JournalScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
