package com.acme.finance.cashmgmt.bankstatement.quota;

public final class RegionalBankStatementReviews {
    private RegionalBankStatementReviews() {}

    /** Starts a regional bank statement review in status draft. */
    public static RegionalBankStatementReview newRegionalBankStatementReview(String code, String label) {
        return new RegionalBankStatementReview(code, label, "", 0, "", 0.0, RegionalBankStatementReviewStatus.DRAFT);
    }
}
