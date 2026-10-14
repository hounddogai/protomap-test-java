package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalSummaryAdjuster(double step) implements JournalSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
