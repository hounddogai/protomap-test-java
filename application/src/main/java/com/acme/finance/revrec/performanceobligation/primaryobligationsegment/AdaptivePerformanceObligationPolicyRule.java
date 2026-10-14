package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.List;

/** A rule a adaptive performance obligation policy must pass. Check returns its problems, or none. */
public interface AdaptivePerformanceObligationPolicyRule {
    List<String> check(AdaptivePerformanceObligationPolicy item);
}
