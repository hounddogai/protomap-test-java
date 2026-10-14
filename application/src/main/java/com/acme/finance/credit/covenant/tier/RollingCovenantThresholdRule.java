package com.acme.finance.credit.covenant.tier;

import java.util.List;

/** A rule a rolling covenant threshold must pass. Check returns its problems, or none. */
public interface RollingCovenantThresholdRule {
    List<String> check(RollingCovenantThreshold item);
}
