package com.acme.finance.investor.fund.ledger;

public final class FundReviews {
    private FundReviews() {}

    /** Starts a fund review in status draft. */
    public static FundReview newFundReview(String code, String name) {
        return new FundReview(code, name, "", "", "", "", 0, "", "", 0, FundReviewStatus.DRAFT);
    }
}
