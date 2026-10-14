package com.acme.finance.spendctl.policybreach.review;

import java.util.List;

/** A rule a seasonal policy breach review must pass. Check returns its problems, or none. */
public interface SeasonalPolicyBreachReviewRule {
    List<String> check(SeasonalPolicyBreachReview item);
}
