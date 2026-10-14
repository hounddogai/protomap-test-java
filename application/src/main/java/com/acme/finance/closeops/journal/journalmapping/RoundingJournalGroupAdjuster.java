package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalGroupAdjuster(double step) implements JournalGroupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
