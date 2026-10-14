package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalJournalDraftAdjuster(double step) implements SeasonalJournalDraftFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalJournalDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
