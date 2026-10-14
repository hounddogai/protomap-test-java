package com.acme.finance.credit.rating.entry;

/** One step of the rating entry calculation. */
public interface RatingEntryAdjuster {
    String describe();

    double adjust(RatingEntry item, double value);
}
