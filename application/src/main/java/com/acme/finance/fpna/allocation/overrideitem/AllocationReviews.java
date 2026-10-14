package com.acme.finance.fpna.allocation.overrideitem;

public final class AllocationReviews {
    private AllocationReviews() {}

    /** Starts a allocation review in status requested. */
    public static AllocationReview newAllocationReview(String code, String title) {
        return new AllocationReview(code, title, 0, "", 0, false, AllocationReviewStatus.REQUESTED);
    }
}
