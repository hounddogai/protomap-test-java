package com.acme.finance.credit.rating.window;

/** One step of the rating rollup calculation. */
public interface RatingRollupModifier {
    String describe();

    double adjust(RatingRollup item, double value);
}
