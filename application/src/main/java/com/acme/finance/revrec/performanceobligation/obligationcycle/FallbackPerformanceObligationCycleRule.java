package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.List;

/** A rule a fallback performance obligation cycle must pass. Check returns its problems, or none. */
public interface FallbackPerformanceObligationCycleRule {
    List<String> check(FallbackPerformanceObligationCycle item);
}
