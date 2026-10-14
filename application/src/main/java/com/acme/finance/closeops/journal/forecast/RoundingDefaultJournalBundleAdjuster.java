package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultJournalBundleAdjuster(double step) implements DefaultJournalBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultJournalBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
