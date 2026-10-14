package com.acme.finance.closeops.consolidation.review;

public final class ConsolidationReviews {
    private ConsolidationReviews() {}

    /** Starts a consolidation review in status open. */
    public static ConsolidationReview newConsolidationReview(String code, String name) {
        return new ConsolidationReview(code, name, "", "", 0, "", 0.0, ConsolidationReviewStatus.OPEN);
    }
}
