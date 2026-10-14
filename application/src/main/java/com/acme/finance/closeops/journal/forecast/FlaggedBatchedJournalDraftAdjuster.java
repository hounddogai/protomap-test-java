package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.flags.Registry;

public record FlaggedBatchedJournalDraftAdjuster(
        Registry flags,
        String flag,
        double percent) implements BatchedJournalDraftModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(BatchedJournalDraft item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
