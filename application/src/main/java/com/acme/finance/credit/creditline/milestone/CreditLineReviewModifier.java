package com.acme.finance.credit.creditline.milestone;

/** One step of the credit line review calculation. */
public interface CreditLineReviewModifier {
    String describe();

    double adjust(CreditLineReview item, double value);
}
