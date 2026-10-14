package com.acme.finance.credit.rating.overrideitem;

public final class RatingLedgers {
    private RatingLedgers() {}

    /** Starts a rating ledger in status created. */
    public static RatingLedger newRatingLedger(String code, String label) {
        return new RatingLedger(code, label, 0.0, 0.0, 0, RatingLedgerStatus.CREATED);
    }
}
