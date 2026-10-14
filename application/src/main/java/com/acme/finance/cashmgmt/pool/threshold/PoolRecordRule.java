package com.acme.finance.cashmgmt.pool.threshold;

import java.util.List;

/** A rule a pool record must pass. Check returns its problems, or none. */
public interface PoolRecordRule {
    List<String> check(PoolRecord item);
}
