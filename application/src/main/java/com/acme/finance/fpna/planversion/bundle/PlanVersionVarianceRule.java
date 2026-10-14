package com.acme.finance.fpna.planversion.bundle;

import java.util.List;

/** A rule a plan version variance must pass. Check returns its problems, or none. */
public interface PlanVersionVarianceRule {
    List<String> check(PlanVersionVariance item);
}
