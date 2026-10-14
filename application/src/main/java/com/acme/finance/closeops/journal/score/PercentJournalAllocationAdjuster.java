package com.acme.finance.closeops.journal.score;

public record PercentJournalAllocationAdjuster(double percent) implements JournalAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
