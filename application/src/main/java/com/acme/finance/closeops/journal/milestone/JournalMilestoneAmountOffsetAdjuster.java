package com.acme.finance.closeops.journal.milestone;

public record JournalMilestoneAmountOffsetAdjuster(double weight) implements JournalMilestoneFactor {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(JournalMilestone item, double value) {
        return value + item.getAmount() * weight;
    }
}
