package com.acme.finance.cashmgmt.pool.rule;

import java.util.List;

/** A rule a global pool tier must pass. Check returns its problems, or none. */
public interface GlobalPoolTierRule {
    List<String> check(GlobalPoolTier item);
}
