package com.acme.finance.investor.distribution.policy;

import java.util.List;

/** A rule a scheduled distribution review must pass. Check returns its problems, or none. */
public interface ScheduledDistributionReviewRule {
    List<String> check(ScheduledDistributionReview item);
}
