package com.acme.finance.revrec.performanceobligation.claim;

import java.util.List;

/** A rule a fallback performance obligation claim must pass. Check returns its problems, or none. */
public interface FallbackPerformanceObligationClaimRule {
    List<String> check(FallbackPerformanceObligationClaim item);
}
