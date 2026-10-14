package com.acme.finance.credit.rating.audit;

/** One step of the rating checkpoint calculation. */
public interface RatingCheckpointModifier {
    String describe();

    double adjust(RatingCheckpoint item, double value);
}
