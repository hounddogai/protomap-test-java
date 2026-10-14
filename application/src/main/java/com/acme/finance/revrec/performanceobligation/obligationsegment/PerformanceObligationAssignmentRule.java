package com.acme.finance.revrec.performanceobligation.obligationsegment;

import java.util.List;

/** A rule a performance obligation assignment must pass. Check returns its problems, or none. */
public interface PerformanceObligationAssignmentRule {
    List<String> check(PerformanceObligationAssignment item);
}
