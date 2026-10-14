package com.acme.finance.credit.rating.threshold;

/** One step of the rating rule calculation. */
public interface RatingRuleAdjuster {
    String describe();

    double adjust(RatingRule item, double value);
}
