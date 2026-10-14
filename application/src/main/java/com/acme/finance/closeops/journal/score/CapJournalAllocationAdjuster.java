package com.acme.finance.closeops.journal.score;

public record CapJournalAllocationAdjuster(double cap) implements JournalAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalAllocation item, double value) {
        return Math.min(value, cap);
    }
}
