package com.acme.finance.revrec.performanceobligation.claim;

import java.util.List;

/** A rule a tiered performance obligation review must pass. Check returns its problems, or none. */
public interface TieredPerformanceObligationReviewRule {
    List<String> check(TieredPerformanceObligationReview item);
}
