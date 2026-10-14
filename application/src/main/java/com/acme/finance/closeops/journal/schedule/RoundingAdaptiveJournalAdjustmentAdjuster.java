package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveJournalAdjustmentAdjuster(double step) implements AdaptiveJournalAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveJournalAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
