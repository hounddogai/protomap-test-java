package com.acme.finance.credit.rating.target;

public record PercentRatingDraftAdjuster(double percent) implements RatingDraftStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
