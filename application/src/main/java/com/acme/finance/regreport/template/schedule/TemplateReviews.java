package com.acme.finance.regreport.template.schedule;

public final class TemplateReviews {
    private TemplateReviews() {}

    /** Starts a template review in status proposed. */
    public static TemplateReview newTemplateReview(String code, String name) {
        return new TemplateReview(code, name, 0, 0.0, "", 0, "", TemplateReviewStatus.PROPOSED);
    }
}
