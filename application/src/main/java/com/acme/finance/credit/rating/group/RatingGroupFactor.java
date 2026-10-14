package com.acme.finance.credit.rating.group;

/** One step of the rating group calculation. */
public interface RatingGroupFactor {
    String describe();

    double adjust(RatingGroup item, double value);
}
