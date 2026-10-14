package com.acme.finance.credit.rating.audit;

/** One step of the rating tier calculation. */
public interface RatingTierFactor {
    String describe();

    double adjust(RatingTier item, double value);
}
