package com.acme.finance.closeops.accrual.ledger;

/** One step of the accrual review calculation. */
public interface AccrualReviewFactor {
    String describe();

    double adjust(AccrualReview item, double value);
}
