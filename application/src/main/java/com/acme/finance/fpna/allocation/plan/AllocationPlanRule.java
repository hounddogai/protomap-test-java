package com.acme.finance.fpna.allocation.plan;

import java.util.List;

/** A rule a allocation plan must pass. Check returns its problems, or none. */
public interface AllocationPlanRule {
    List<String> check(AllocationPlan item);
}
