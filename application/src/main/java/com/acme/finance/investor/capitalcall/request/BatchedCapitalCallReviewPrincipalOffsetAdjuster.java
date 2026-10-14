package com.acme.finance.investor.capitalcall.request;

public record BatchedCapitalCallReviewPrincipalOffsetAdjuster(double weight) implements BatchedCapitalCallReviewFactor {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(BatchedCapitalCallReview item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
