package com.acme.finance.credit.rating.entry;

/** One step of the rating segment calculation. */
public interface RatingSegmentAdjuster {
    String describe();

    double adjust(RatingSegment item, double value);
}
