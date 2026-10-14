package com.acme.finance.credit.rating.request;

public record PercentFallbackRatingBaselineAdjuster(double percent) implements FallbackRatingBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackRatingBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
