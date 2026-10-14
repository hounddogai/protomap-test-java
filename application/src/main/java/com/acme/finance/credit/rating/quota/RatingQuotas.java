package com.acme.finance.credit.rating.quota;

public final class RatingQuotas {
    private RatingQuotas() {}

    /** Starts a rating quota in status idle. */
    public static RatingQuota newRatingQuota(String code, String title) {
        return new RatingQuota(code, title, 0, "", 0.0, RatingQuotaStatus.IDLE);
    }
}
