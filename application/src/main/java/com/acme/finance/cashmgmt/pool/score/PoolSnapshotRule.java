package com.acme.finance.cashmgmt.pool.score;

import java.util.List;

/** A rule a pool snapshot must pass. Check returns its problems, or none. */
public interface PoolSnapshotRule {
    List<String> check(PoolSnapshot item);
}
