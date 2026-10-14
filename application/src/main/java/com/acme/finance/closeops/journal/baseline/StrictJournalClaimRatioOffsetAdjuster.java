package com.acme.finance.closeops.journal.baseline;

public record StrictJournalClaimRatioOffsetAdjuster(double weight) implements StrictJournalClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(StrictJournalClaim item, double value) {
        return value + item.getRatio() * weight;
    }
}
