package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.List;

/** A rule a performance obligation audit must pass. Check returns its problems, or none. */
public interface PerformanceObligationAuditRule {
    List<String> check(PerformanceObligationAudit item);
}
