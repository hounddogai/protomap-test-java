package com.acme.finance.credit.rating.window;

/** One step of the adaptive rating rule calculation. */
public interface AdaptiveRatingRuleFactor {
    String describe();

    double adjust(AdaptiveRatingRule item, double value);
}
