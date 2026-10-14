package com.acme.finance.taxops.withholding.withholdingreview;

public final class TieredWithholdingReviews {
    private TieredWithholdingReviews() {}

    /** Starts a tiered withholding review in status created. */
    public static TieredWithholdingReview newTieredWithholdingReview(String code, String name) {
        return new TieredWithholdingReview(code, name, "", "", 0.0, TieredWithholdingReviewStatus.CREATED);
    }
}
