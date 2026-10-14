package com.acme.finance.credit.rating.batch;

public final class RatingTemplates {
    private RatingTemplates() {}

    /** Starts a rating template in status created. */
    public static RatingTemplate newRatingTemplate(String code, String title) {
        return new RatingTemplate(code, title, 0.0, "", 0, RatingTemplateStatus.CREATED);
    }
}
