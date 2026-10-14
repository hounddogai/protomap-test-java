package com.acme.finance.investor.capitalcall.request;

/** One step of the batched capital call review calculation. */
public interface BatchedCapitalCallReviewFactor {
    String describe();

    double adjust(BatchedCapitalCallReview item, double value);
}
