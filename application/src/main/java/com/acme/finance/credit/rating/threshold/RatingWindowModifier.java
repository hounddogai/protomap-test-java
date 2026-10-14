package com.acme.finance.credit.rating.threshold;

/** One step of the rating window calculation. */
public interface RatingWindowModifier {
    String describe();

    double adjust(RatingWindow item, double value);
}
