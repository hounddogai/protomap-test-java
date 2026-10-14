package com.acme.finance.investor.capitalcall.window;

/** One step of the capital call review calculation. */
public interface CapitalCallReviewAdjuster {
    String describe();

    double adjust(CapitalCallReview item, double value);
}
