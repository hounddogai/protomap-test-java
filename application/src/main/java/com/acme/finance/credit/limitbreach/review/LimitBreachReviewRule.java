package com.acme.finance.credit.limitbreach.review;

import java.util.List;

/** A rule a limit breach review must pass. Check returns its problems, or none. */
public interface LimitBreachReviewRule {
    List<String> check(LimitBreachReview item);
}
