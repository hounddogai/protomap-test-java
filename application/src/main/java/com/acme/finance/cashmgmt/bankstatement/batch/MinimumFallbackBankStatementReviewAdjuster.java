package com.acme.finance.cashmgmt.bankstatement.batch;

public record MinimumFallbackBankStatementReviewAdjuster(double minimum) implements FallbackBankStatementReviewStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackBankStatementReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
