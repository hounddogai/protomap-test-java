package com.acme.finance.cashmgmt.pool.segment;

/** One step of the pool segment calculation. */
public interface PoolSegmentStep {
    String describe();

    double adjust(PoolSegment item, double value);
}
