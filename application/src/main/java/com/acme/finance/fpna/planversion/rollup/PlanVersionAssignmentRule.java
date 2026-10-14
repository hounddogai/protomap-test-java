package com.acme.finance.fpna.planversion.rollup;

import java.util.List;

/** A rule a plan version assignment must pass. Check returns its problems, or none. */
public interface PlanVersionAssignmentRule {
    List<String> check(PlanVersionAssignment item);
}
