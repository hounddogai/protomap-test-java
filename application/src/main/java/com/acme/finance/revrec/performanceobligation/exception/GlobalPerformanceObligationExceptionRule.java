package com.acme.finance.revrec.performanceobligation.exception;

import java.util.List;

/** A rule a global performance obligation exception must pass. Check returns its problems, or none. */
public interface GlobalPerformanceObligationExceptionRule {
    List<String> check(GlobalPerformanceObligationException item);
}
