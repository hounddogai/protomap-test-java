package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.List;

/** A rule a scheduled performance obligation adjustment must pass. Check returns its problems, or none. */
public interface ScheduledPerformanceObligationAdjustmentRule {
    List<String> check(ScheduledPerformanceObligationAdjustment item);
}
