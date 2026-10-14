package com.acme.finance.credit.rating.audit;

public record PercentRatingReviewAdjuster(double percent) implements RatingReviewModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
