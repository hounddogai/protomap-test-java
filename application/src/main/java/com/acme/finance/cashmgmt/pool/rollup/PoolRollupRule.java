package com.acme.finance.cashmgmt.pool.rollup;

import java.util.List;

/** A rule a pool rollup must pass. Check returns its problems, or none. */
public interface PoolRollupRule {
    List<String> check(PoolRollup item);
}
