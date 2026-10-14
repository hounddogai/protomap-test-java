package com.acme.finance.fpna.planversion.versionallocation;

import java.util.List;

/** A rule a regional plan version allocation must pass. Check returns its problems, or none. */
public interface RegionalPlanVersionAllocationRule {
    List<String> check(RegionalPlanVersionAllocation item);
}
