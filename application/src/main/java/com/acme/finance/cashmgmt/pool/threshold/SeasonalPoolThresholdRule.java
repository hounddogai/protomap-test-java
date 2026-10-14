package com.acme.finance.cashmgmt.pool.threshold;

import java.util.List;

/** A rule a seasonal pool threshold must pass. Check returns its problems, or none. */
public interface SeasonalPoolThresholdRule {
    List<String> check(SeasonalPoolThreshold item);
}
