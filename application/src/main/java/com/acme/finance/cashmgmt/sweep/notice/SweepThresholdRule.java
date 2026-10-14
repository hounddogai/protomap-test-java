package com.acme.finance.cashmgmt.sweep.notice;

import java.util.List;

/** A rule a sweep threshold must pass. Check returns its problems, or none. */
public interface SweepThresholdRule {
    List<String> check(SweepThreshold item);
}
