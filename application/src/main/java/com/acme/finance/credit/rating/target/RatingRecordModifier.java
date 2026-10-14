package com.acme.finance.credit.rating.target;

/** One step of the rating record calculation. */
public interface RatingRecordModifier {
    String describe();

    double adjust(RatingRecord item, double value);
}
