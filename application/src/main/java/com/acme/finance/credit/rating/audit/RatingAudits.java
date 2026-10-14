package com.acme.finance.credit.rating.audit;

public final class RatingAudits {
    private RatingAudits() {}

    /** Starts a rating audit in status new. */
    public static RatingAudit newRatingAudit(String code, String title) {
        return new RatingAudit(code, title, "", 0, 0, "", 0.0, 0, RatingAuditStatus.NEW);
    }
}
