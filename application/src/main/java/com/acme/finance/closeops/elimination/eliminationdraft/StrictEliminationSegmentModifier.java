package com.acme.finance.closeops.elimination.eliminationdraft;

/** One step of the strict elimination segment calculation. */
public interface StrictEliminationSegmentModifier {
    String describe();

    double adjust(StrictEliminationSegment item, double value);
}
