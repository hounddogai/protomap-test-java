package com.acme.finance.cashmgmt.sweep.policy;

import java.util.List;

/** A rule a sweep tier must pass. Check returns its problems, or none. */
public interface SweepTierRule {
    List<String> check(SweepTier item);
}
