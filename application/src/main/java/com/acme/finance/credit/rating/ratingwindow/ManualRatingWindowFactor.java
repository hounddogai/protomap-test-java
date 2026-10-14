package com.acme.finance.credit.rating.ratingwindow;

/** One step of the manual rating window calculation. */
public interface ManualRatingWindowFactor {
    String describe();

    double adjust(ManualRatingWindow item, double value);
}
