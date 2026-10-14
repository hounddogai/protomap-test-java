package com.acme.finance.credit.rating.ratingwindow;

public final class AdaptiveRatingRecords {
    private AdaptiveRatingRecords() {}

    /** Starts a adaptive rating record in status new. */
    public static AdaptiveRatingRecord newAdaptiveRatingRecord(String code, String name) {
        return new AdaptiveRatingRecord(code, name, "", "", 0, "", 0, AdaptiveRatingRecordStatus.NEW);
    }
}
