package com.acme.finance.credit.rating.quota;

/** One step of the rating baseline calculation. */
public interface RatingBaselineModifier {
    String describe();

    double adjust(RatingBaseline item, double value);
}
