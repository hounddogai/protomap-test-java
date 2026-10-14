package com.acme.finance.investor.capitalcall.window;

public record CapitalCallReviewQuantityOffsetAdjuster(double weight) implements CapitalCallReviewAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(CapitalCallReview item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
