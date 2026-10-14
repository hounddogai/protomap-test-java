package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalAllocationAdjuster(double step) implements JournalAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
