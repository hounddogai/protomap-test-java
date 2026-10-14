package com.acme.finance.revrec.performanceobligation.segment;

import java.util.List;

/** A rule a performance obligation segment must pass. Check returns its problems, or none. */
public interface PerformanceObligationSegmentRule {
    List<String> check(PerformanceObligationSegment item);
}
