package com.acme.finance.investor.nav.review;

/** One step of the nav review calculation. */
public interface NavReviewFactor {
    String describe();

    double adjust(NavReview item, double value);
}
