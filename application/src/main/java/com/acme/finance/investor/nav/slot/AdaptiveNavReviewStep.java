package com.acme.finance.investor.nav.slot;

/** One step of the adaptive nav review calculation. */
public interface AdaptiveNavReviewStep {
    String describe();

    double adjust(AdaptiveNavReview item, double value);
}
