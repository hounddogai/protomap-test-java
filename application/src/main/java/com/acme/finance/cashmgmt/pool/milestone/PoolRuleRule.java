package com.acme.finance.cashmgmt.pool.milestone;

import java.util.List;

/** A rule a pool rule must pass. Check returns its problems, or none. */
public interface PoolRuleRule {
    List<String> check(PoolRule item);
}
