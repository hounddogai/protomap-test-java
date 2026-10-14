package com.acme.finance.cashmgmt.bankstatement.batch;

public final class FallbackBankStatementReviews {
    private FallbackBankStatementReviews() {}

    /** Starts a fallback bank statement review in status draft. */
    public static FallbackBankStatementReview newFallbackBankStatementReview(String code, String label) {
        return new FallbackBankStatementReview(code, label, 0, 0.0, 0.0, "", FallbackBankStatementReviewStatus.DRAFT);
    }
}
