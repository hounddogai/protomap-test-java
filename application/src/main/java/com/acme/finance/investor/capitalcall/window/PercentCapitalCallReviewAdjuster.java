package com.acme.finance.investor.capitalcall.window;

public record PercentCapitalCallReviewAdjuster(double percent) implements CapitalCallReviewAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CapitalCallReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
