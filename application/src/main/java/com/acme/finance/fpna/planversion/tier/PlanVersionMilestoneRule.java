package com.acme.finance.fpna.planversion.tier;

import java.util.List;

/** A rule a plan version milestone must pass. Check returns its problems, or none. */
public interface PlanVersionMilestoneRule {
    List<String> check(PlanVersionMilestone item);
}
