package com.acme.finance.cashmgmt.sweep.notice;

import java.util.List;

/** A rule a seasonal sweep threshold must pass. Check returns its problems, or none. */
public interface SeasonalSweepThresholdRule {
    List<String> check(SeasonalSweepThreshold item);
}
