package com.acme.finance.credit.rating.window;

import java.util.List;

/** A rule a rating plan must pass. Check returns its problems, or none. */
public interface RatingPlanRule {
    List<String> check(RatingPlan item);
}
