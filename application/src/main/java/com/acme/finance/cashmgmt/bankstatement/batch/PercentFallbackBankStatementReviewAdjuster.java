package com.acme.finance.cashmgmt.bankstatement.batch;

public record PercentFallbackBankStatementReviewAdjuster(double percent) implements FallbackBankStatementReviewStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackBankStatementReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
