package com.acme.finance.taxops.nexus.baseline;

/** One step of the nexus segment calculation. */
public interface NexusSegmentFactor {
    String describe();

    double adjust(NexusSegment item, double value);
}
