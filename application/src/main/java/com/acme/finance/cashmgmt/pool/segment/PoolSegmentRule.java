package com.acme.finance.cashmgmt.pool.segment;

import java.util.List;

/** A rule a pool segment must pass. Check returns its problems, or none. */
public interface PoolSegmentRule {
    List<String> check(PoolSegment item);
}
