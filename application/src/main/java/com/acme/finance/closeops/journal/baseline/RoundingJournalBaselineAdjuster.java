package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalBaselineAdjuster(double step) implements JournalBaselineModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
