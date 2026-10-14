package com.acme.finance.cashmgmt.bankstatement.batch;

public record FallbackBankStatementReviewMinimumOffsetAdjuster(
        double weight) implements FallbackBankStatementReviewStep {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(FallbackBankStatementReview item, double value) {
        return value + item.getMinimum() * weight;
    }
}
