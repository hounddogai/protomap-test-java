package com.acme.finance.credit.rating.target;

public final class RatingRecords {
    private RatingRecords() {}

    /** Starts a rating record in status new. */
    public static RatingRecord newRatingRecord(String code, String title) {
        return new RatingRecord(code, title, 0.0, 0.0, "", 0, "", 0.0, RatingRecordStatus.NEW);
    }
}
