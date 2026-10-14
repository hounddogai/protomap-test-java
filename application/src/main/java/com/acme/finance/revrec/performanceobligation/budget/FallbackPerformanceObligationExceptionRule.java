package com.acme.finance.revrec.performanceobligation.budget;

import java.util.List;

/** A rule a fallback performance obligation exception must pass. Check returns its problems, or none. */
public interface FallbackPerformanceObligationExceptionRule {
    List<String> check(FallbackPerformanceObligationException item);
}
