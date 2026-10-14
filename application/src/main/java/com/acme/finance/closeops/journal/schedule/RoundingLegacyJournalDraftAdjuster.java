package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyJournalDraftAdjuster(double step) implements LegacyJournalDraftFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyJournalDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
