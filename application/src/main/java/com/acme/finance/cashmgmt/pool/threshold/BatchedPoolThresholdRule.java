package com.acme.finance.cashmgmt.pool.threshold;

import java.util.List;

/** A rule a batched pool threshold must pass. Check returns its problems, or none. */
public interface BatchedPoolThresholdRule {
    List<String> check(BatchedPoolThreshold item);
}
