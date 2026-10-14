package com.acme.finance.investor.capitalcall.request;

import java.util.HashMap;

public final class BatchedCapitalCallReviews {
    private BatchedCapitalCallReviews() {}

    /** Starts a batched capital call review in status idle. */
    public static BatchedCapitalCallReview newBatchedCapitalCallReview(String code, String title) {
        return new BatchedCapitalCallReview(code, title, "", 0.0, new HashMap<>(), BatchedCapitalCallReviewStatus.IDLE);
    }
}
