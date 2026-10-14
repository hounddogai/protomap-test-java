package com.acme.finance.revrec.performanceobligation.segment;

import java.util.List;

/** A rule a performance obligation bundle must pass. Check returns its problems, or none. */
public interface PerformanceObligationBundleRule {
    List<String> check(PerformanceObligationBundle item);
}
