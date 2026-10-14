package com.acme.finance.leasing.renewal.review;

import java.util.List;

/** A rule a renewal review must pass. Check returns its problems, or none. */
public interface RenewalReviewRule {
    List<String> check(RenewalReview item);
}
