package com.acme.finance.cashmgmt.pool.milestone;

import java.util.List;

/** A rule a pool score must pass. Check returns its problems, or none. */
public interface PoolScoreRule {
    List<String> check(PoolScore item);
}
