package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.List;

/** A rule a batched performance obligation target must pass. Check returns its problems, or none. */
public interface BatchedPerformanceObligationTargetRule {
    List<String> check(BatchedPerformanceObligationTarget item);
}
