package com.acme.finance.closeops.journal.tier;

public record LenientJournalTierEndsAtOffsetAdjuster(double weight) implements LenientJournalTierAdjuster {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(LenientJournalTier item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
