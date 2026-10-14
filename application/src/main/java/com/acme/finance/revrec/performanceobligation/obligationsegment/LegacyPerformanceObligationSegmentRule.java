package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.List;

/** A rule a legacy performance obligation segment must pass. Check returns its problems, or none. */
public interface LegacyPerformanceObligationSegmentRule {
    List<String> check(LegacyPerformanceObligationSegment item);
}
