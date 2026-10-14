package com.acme.finance.credit.rating.target;

import java.util.List;

/** A rule a capped rating plan must pass. Check returns its problems, or none. */
public interface CappedRatingPlanRule {
    List<String> check(CappedRatingPlan item);
}
