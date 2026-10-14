package com.acme.finance.credit.rating.audit;

/** One step of the rating review calculation. */
public interface RatingReviewModifier {
    String describe();

    double adjust(RatingReview item, double value);
}
