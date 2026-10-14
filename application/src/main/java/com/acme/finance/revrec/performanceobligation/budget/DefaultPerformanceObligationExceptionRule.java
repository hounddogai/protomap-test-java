package com.acme.finance.revrec.performanceobligation.budget;

import java.util.List;

/** A rule a default performance obligation exception must pass. Check returns its problems, or none. */
public interface DefaultPerformanceObligationExceptionRule {
    List<String> check(DefaultPerformanceObligationException item);
}
