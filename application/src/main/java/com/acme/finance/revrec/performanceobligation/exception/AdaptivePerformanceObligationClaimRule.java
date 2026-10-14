package com.acme.finance.revrec.performanceobligation.exception;

import java.util.List;

/** A rule a adaptive performance obligation claim must pass. Check returns its problems, or none. */
public interface AdaptivePerformanceObligationClaimRule {
    List<String> check(AdaptivePerformanceObligationClaim item);
}
