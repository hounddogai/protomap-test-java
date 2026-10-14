package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.List;

/** A rule a headcount plan assignment must pass. Check returns its problems, or none. */
public interface HeadcountPlanAssignmentRule {
    List<String> check(HeadcountPlanAssignment item);
}
