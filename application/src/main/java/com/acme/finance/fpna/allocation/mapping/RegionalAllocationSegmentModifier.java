package com.acme.finance.fpna.allocation.mapping;

/** One step of the regional allocation segment calculation. */
public interface RegionalAllocationSegmentModifier {
    String describe();

    double adjust(RegionalAllocationSegment item, double value);
}
