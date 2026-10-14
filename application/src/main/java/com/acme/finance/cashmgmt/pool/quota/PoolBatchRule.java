package com.acme.finance.cashmgmt.pool.quota;

import java.util.List;

/** A rule a pool batch must pass. Check returns its problems, or none. */
public interface PoolBatchRule {
    List<String> check(PoolBatch item);
}
