package com.acme.finance.credit.rating.snapshot;

import java.util.List;

/** A rule a capped rating milestone must pass. Check returns its problems, or none. */
public interface CappedRatingMilestoneRule {
    List<String> check(CappedRatingMilestone item);
}
