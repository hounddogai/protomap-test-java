package com.acme.finance.investor.commitment.draft;

public record CommitmentTierEndsAtOffsetAdjuster(double weight) implements CommitmentTierFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(CommitmentTier item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
