package com.acme.finance.credit.rating.budget;

import java.util.List;

/** A rule a rating milestone must pass. Check returns its problems, or none. */
public interface RatingMilestoneRule {
    List<String> check(RatingMilestone item);
}
