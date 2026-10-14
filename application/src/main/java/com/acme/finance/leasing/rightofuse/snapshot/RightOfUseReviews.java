package com.acme.finance.leasing.rightofuse.snapshot;

public final class RightOfUseReviews {
    private RightOfUseReviews() {}

    /** Starts a right of use review in status open. */
    public static RightOfUseReview newRightOfUseReview(String code, String title) {
        return new RightOfUseReview(code, title, "", 0, "", 0, "", false, 0, "", 0.0, RightOfUseReviewStatus.OPEN);
    }
}
