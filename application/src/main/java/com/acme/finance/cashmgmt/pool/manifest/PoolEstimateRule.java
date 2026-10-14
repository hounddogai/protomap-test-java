package com.acme.finance.cashmgmt.pool.manifest;

import java.util.List;

/** A rule a pool estimate must pass. Check returns its problems, or none. */
public interface PoolEstimateRule {
    List<String> check(PoolEstimate item);
}
