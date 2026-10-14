package com.acme.finance.investor.distribution.review;

import java.util.List;

/** A rule a strict distribution review must pass. Check returns its problems, or none. */
public interface StrictDistributionReviewRule {
    List<String> check(StrictDistributionReview item);
}
