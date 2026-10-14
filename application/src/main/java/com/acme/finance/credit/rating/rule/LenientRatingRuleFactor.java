package com.acme.finance.credit.rating.rule;

/** One step of the lenient rating rule calculation. */
public interface LenientRatingRuleFactor {
    String describe();

    double adjust(LenientRatingRule item, double value);
}
