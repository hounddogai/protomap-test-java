package com.acme.finance.cashmgmt.sweep.review;

/** One step of the sweep segment calculation. */
public interface SweepSegmentModifier {
    String describe();

    double adjust(SweepSegment item, double value);
}
