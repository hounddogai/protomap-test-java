package com.acme.finance.revrec.performanceobligation.window;

import java.util.List;

/** A rule a performance obligation threshold must pass. Check returns its problems, or none. */
public interface PerformanceObligationThresholdRule {
    List<String> check(PerformanceObligationThreshold item);
}
