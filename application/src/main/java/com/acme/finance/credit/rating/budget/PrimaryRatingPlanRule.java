package com.acme.finance.credit.rating.budget;

import java.util.List;

/** A rule a primary rating plan must pass. Check returns its problems, or none. */
public interface PrimaryRatingPlanRule {
    List<String> check(PrimaryRatingPlan item);
}
