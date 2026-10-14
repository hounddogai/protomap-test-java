package com.acme.finance.closeops.periodclose.budget;

import java.util.List;

/** A rule a batched period close milestone must pass. Check returns its problems, or none. */
public interface BatchedPeriodCloseMilestoneRule {
    List<String> check(BatchedPeriodCloseMilestone item);
}
