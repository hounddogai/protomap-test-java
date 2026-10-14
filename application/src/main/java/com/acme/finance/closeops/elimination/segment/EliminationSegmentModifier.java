package com.acme.finance.closeops.elimination.segment;

/** One step of the elimination segment calculation. */
public interface EliminationSegmentModifier {
    String describe();

    double adjust(EliminationSegment item, double value);
}
