package com.acme.finance.fpna.planversion.allocation;

import java.util.List;

/** A rule a plan version allocation must pass. Check returns its problems, or none. */
public interface PlanVersionAllocationRule {
    List<String> check(PlanVersionAllocation item);
}
