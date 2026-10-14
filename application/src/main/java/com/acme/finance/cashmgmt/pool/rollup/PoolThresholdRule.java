package com.acme.finance.cashmgmt.pool.rollup;

import java.util.List;

/** A rule a pool threshold must pass. Check returns its problems, or none. */
public interface PoolThresholdRule {
    List<String> check(PoolThreshold item);
}
