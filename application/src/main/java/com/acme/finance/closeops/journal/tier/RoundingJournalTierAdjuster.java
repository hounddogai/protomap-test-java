package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalTierAdjuster(double step) implements JournalTierModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
