package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.List;

/** A rule a performance obligation exception must pass. Check returns its problems, or none. */
public interface PerformanceObligationExceptionRule {
    List<String> check(PerformanceObligationException item);
}
