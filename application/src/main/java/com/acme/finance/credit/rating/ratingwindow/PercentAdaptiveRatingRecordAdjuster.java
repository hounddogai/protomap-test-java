package com.acme.finance.credit.rating.ratingwindow;

public record PercentAdaptiveRatingRecordAdjuster(double percent) implements AdaptiveRatingRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveRatingRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
