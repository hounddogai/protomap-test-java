package com.acme.finance.revrec.performanceobligation.metric;

import java.util.List;

/** A rule a performance obligation metric must pass. Check returns its problems, or none. */
public interface PerformanceObligationMetricRule {
    List<String> check(PerformanceObligationMetric item);
}
