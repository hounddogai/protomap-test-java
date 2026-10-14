package com.acme.finance.closeops.journal.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalMilestoneAdjuster(double step) implements JournalMilestoneFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
