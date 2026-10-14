package com.acme.finance.credit.rating.quota;

public record PercentRatingBaselineAdjuster(double percent) implements RatingBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
