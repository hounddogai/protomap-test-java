package com.acme.finance.closeops.consolidation.review;

/** One step of the consolidation review calculation. */
public interface ConsolidationReviewFactor {
    String describe();

    double adjust(ConsolidationReview item, double value);
}
