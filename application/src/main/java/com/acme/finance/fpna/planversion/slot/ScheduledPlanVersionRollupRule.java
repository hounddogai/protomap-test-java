package com.acme.finance.fpna.planversion.slot;

import java.util.List;

/** A rule a scheduled plan version rollup must pass. Check returns its problems, or none. */
public interface ScheduledPlanVersionRollupRule {
    List<String> check(ScheduledPlanVersionRollup item);
}
