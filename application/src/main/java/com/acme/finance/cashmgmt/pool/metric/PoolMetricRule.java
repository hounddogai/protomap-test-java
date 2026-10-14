package com.acme.finance.cashmgmt.pool.metric;

import java.util.List;

/** A rule a pool metric must pass. Check returns its problems, or none. */
public interface PoolMetricRule {
    List<String> check(PoolMetric item);
}
