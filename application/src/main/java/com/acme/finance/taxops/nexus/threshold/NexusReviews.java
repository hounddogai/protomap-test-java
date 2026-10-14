package com.acme.finance.taxops.nexus.threshold;

public final class NexusReviews {
    private NexusReviews() {}

    /** Starts a nexus review in status created. */
    public static NexusReview newNexusReview(String code, String name) {
        return new NexusReview(code, name, "", "", 0, 0.0, "", NexusReviewStatus.CREATED);
    }
}
