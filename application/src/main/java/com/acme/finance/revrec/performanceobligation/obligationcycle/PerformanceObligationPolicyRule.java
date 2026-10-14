package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.List;

/** A rule a performance obligation policy must pass. Check returns its problems, or none. */
public interface PerformanceObligationPolicyRule {
    List<String> check(PerformanceObligationPolicy item);
}
