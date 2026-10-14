package com.acme.finance.cashmgmt.sweep.segment;

import java.util.List;

/** A rule a sweep summary must pass. Check returns its problems, or none. */
public interface SweepSummaryRule {
    List<String> check(SweepSummary item);
}
