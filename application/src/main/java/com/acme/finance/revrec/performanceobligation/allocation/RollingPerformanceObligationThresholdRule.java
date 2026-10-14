package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.List;

/** A rule a rolling performance obligation threshold must pass. Check returns its problems, or none. */
public interface RollingPerformanceObligationThresholdRule {
    List<String> check(RollingPerformanceObligationThreshold item);
}
