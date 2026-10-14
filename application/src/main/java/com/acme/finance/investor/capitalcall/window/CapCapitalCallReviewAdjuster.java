package com.acme.finance.investor.capitalcall.window;

public record CapCapitalCallReviewAdjuster(double cap) implements CapitalCallReviewAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CapitalCallReview item, double value) {
        return Math.min(value, cap);
    }
}
