package com.acme.finance.investor.nav.slot;

public record AdaptiveNavReviewWindowDaysOffsetAdjuster(double weight) implements AdaptiveNavReviewStep {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(AdaptiveNavReview item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
