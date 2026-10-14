package com.acme.finance.fpna.planversion.versionallocation;

import java.util.List;

/** A rule a fallback plan version allocation must pass. Check returns its problems, or none. */
public interface FallbackPlanVersionAllocationRule {
    List<String> check(FallbackPlanVersionAllocation item);
}
