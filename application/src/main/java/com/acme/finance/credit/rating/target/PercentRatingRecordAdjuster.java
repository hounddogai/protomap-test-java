package com.acme.finance.credit.rating.target;

public record PercentRatingRecordAdjuster(double percent) implements RatingRecordModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
