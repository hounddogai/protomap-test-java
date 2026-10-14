package com.acme.finance.regreport.submission.cycle;

public record RegionalSubmissionTierEndsAtOffsetAdjuster(double weight) implements RegionalSubmissionTierModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(RegionalSubmissionTier item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
