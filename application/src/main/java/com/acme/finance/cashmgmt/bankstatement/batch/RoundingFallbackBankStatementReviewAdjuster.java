package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackBankStatementReviewAdjuster(double step) implements FallbackBankStatementReviewStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackBankStatementReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
