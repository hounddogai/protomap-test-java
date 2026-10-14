package com.acme.finance.regreport.template.profile;

import java.util.HashMap;

public final class PrimaryTemplateReviews {
    private PrimaryTemplateReviews() {}

    /** Starts a primary template review in status planned. */
    public static PrimaryTemplateReview newPrimaryTemplateReview(String code, String label) {
        return new PrimaryTemplateReview(
                code,
                label,
                new HashMap<>(),
                0.0,
                "",
                0.0,
                0,
                "",
                0.0,
                0,
                "",
                PrimaryTemplateReviewStatus.PLANNED);
    }
}
