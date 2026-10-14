package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.List;

/** A rule a fallback performance obligation group must pass. Check returns its problems, or none. */
public interface FallbackPerformanceObligationGroupRule {
    List<String> check(FallbackPerformanceObligationGroup item);
}
