package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.List;

/** A rule a performance obligation review must pass. Check returns its problems, or none. */
public interface PerformanceObligationReviewRule {
    List<String> check(PerformanceObligationReview item);
}
