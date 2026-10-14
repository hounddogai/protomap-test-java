package com.acme.finance.credit.rating.snapshot;

/** One step of the rating snapshot calculation. */
public interface RatingSnapshotStep {
    String describe();

    double adjust(RatingSnapshot item, double value);
}
