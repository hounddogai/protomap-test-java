package com.acme.finance.taxops.withholding.withholdingreview;

/** One step of the tiered withholding review calculation. */
public interface TieredWithholdingReviewFactor {
    String describe();

    double adjust(TieredWithholdingReview item, double value);
}
