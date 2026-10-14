package com.acme.finance.fpna.headcountplan.milestone;

import java.util.List;

/** A rule a headcount plan milestone must pass. Check returns its problems, or none. */
public interface HeadcountPlanMilestoneRule {
    List<String> check(HeadcountPlanMilestone item);
}
