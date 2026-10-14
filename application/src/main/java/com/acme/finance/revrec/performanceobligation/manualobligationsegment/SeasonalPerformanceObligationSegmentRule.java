package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.List;

/** A rule a seasonal performance obligation segment must pass. Check returns its problems, or none. */
public interface SeasonalPerformanceObligationSegmentRule {
    List<String> check(SeasonalPerformanceObligationSegment item);
}
