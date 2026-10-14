package com.acme.finance.spendctl.policybreach.forecast;

import java.util.List;

/** A rule a policy breach review must pass. Check returns its problems, or none. */
public interface PolicyBreachReviewRule {
    List<String> check(PolicyBreachReview item);
}
