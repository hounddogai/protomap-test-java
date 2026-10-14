package com.acme.finance.credit.rating.group;

/** One step of the rating summary calculation. */
public interface RatingSummaryFactor {
    String describe();

    double adjust(RatingSummary item, double value);
}
