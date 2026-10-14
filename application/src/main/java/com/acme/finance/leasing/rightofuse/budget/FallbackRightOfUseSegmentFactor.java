package com.acme.finance.leasing.rightofuse.budget;

/** One step of the fallback right of use segment calculation. */
public interface FallbackRightOfUseSegmentFactor {
    String describe();

    double adjust(FallbackRightOfUseSegment item, double value);
}
