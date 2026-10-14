package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.HashMap;

public final class BankStatementReviews {
    private BankStatementReviews() {}

    /** Starts a bank statement review in status proposed. */
    public static BankStatementReview newBankStatementReview(String code, String title) {
        return new BankStatementReview(
                code,
                title,
                0.0,
                0,
                0.0,
                "",
                new HashMap<>(),
                false,
                "",
                "",
                "",
                BankStatementReviewStatus.PROPOSED);
    }
}
