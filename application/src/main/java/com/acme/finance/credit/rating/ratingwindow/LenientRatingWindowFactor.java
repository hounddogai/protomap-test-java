package com.acme.finance.credit.rating.ratingwindow;

/** One step of the lenient rating window calculation. */
public interface LenientRatingWindowFactor {
    String describe();

    double adjust(LenientRatingWindow item, double value);
}
