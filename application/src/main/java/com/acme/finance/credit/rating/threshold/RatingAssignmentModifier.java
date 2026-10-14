package com.acme.finance.credit.rating.threshold;

/** One step of the rating assignment calculation. */
public interface RatingAssignmentModifier {
    String describe();

    double adjust(RatingAssignment item, double value);
}
