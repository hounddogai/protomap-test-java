package com.acme.finance.investor.nav.review;

public record PercentNavReviewAdjuster(double percent) implements NavReviewFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
