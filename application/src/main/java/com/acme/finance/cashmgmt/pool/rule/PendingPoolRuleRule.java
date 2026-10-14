package com.acme.finance.cashmgmt.pool.rule;

import java.util.List;

/** A rule a pending pool rule must pass. Check returns its problems, or none. */
public interface PendingPoolRuleRule {
    List<String> check(PendingPoolRule item);
}
