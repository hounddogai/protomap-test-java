package com.acme.finance.fpna.planversion.rollup;

import java.util.List;

/** A rule a plan version rollup must pass. Check returns its problems, or none. */
public interface PlanVersionRollupRule {
    List<String> check(PlanVersionRollup item);
}
