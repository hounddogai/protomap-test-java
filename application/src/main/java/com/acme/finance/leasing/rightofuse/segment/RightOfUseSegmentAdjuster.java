package com.acme.finance.leasing.rightofuse.segment;

/** One step of the right of use segment calculation. */
public interface RightOfUseSegmentAdjuster {
    String describe();

    double adjust(RightOfUseSegment item, double value);
}
