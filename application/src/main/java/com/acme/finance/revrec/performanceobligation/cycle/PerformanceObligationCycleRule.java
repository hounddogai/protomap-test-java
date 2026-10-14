package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.List;

/** A rule a performance obligation cycle must pass. Check returns its problems, or none. */
public interface PerformanceObligationCycleRule {
    List<String> check(PerformanceObligationCycle item);
}
