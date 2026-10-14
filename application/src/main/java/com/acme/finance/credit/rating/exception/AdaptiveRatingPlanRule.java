package com.acme.finance.credit.rating.exception;

import java.util.List;

/** A rule a adaptive rating plan must pass. Check returns its problems, or none. */
public interface AdaptiveRatingPlanRule {
    List<String> check(AdaptiveRatingPlan item);
}
