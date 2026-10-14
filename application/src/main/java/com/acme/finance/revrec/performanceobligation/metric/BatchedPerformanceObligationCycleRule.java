package com.acme.finance.revrec.performanceobligation.metric;

import java.util.List;

/** A rule a batched performance obligation cycle must pass. Check returns its problems, or none. */
public interface BatchedPerformanceObligationCycleRule {
    List<String> check(BatchedPerformanceObligationCycle item);
}
