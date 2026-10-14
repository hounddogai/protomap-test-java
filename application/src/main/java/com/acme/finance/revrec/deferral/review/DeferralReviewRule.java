package com.acme.finance.revrec.deferral.review;

import java.util.List;

/** A rule a deferral review must pass. Check returns its problems, or none. */
public interface DeferralReviewRule {
    List<String> check(DeferralReview item);
}
