package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.List;

/** A rule a tiered performance obligation segment must pass. Check returns its problems, or none. */
public interface TieredPerformanceObligationSegmentRule {
    List<String> check(TieredPerformanceObligationSegment item);
}
