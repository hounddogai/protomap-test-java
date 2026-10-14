package com.acme.finance.investor.distribution.variance;

import java.util.List;

/** A rule a distribution review must pass. Check returns its problems, or none. */
public interface DistributionReviewRule {
    List<String> check(DistributionReview item);
}
