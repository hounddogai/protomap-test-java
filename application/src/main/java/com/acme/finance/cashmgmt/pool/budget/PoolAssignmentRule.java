package com.acme.finance.cashmgmt.pool.budget;

import java.util.List;

/** A rule a pool assignment must pass. Check returns its problems, or none. */
public interface PoolAssignmentRule {
    List<String> check(PoolAssignment item);
}
