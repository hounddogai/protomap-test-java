package com.acme.finance.revrec.performanceobligation.template;

import java.util.List;

/** A rule a performance obligation quota must pass. Check returns its problems, or none. */
public interface PerformanceObligationQuotaRule {
    List<String> check(PerformanceObligationQuota item);
}
