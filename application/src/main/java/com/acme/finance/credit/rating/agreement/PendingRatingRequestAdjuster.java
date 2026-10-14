package com.acme.finance.credit.rating.agreement;

/** One step of the pending rating request calculation. */
public interface PendingRatingRequestAdjuster {
    String describe();

    double adjust(PendingRatingRequest item, double value);
}
