package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingJournalBaselineAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingJournalBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingJournalBaseline item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
