package com.acme.finance.credit.rating.threshold;

public record PercentRatingWindowAdjuster(double percent) implements RatingWindowModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
