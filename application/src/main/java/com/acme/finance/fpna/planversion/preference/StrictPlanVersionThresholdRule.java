package com.acme.finance.fpna.planversion.preference;

import java.util.List;

/** A rule a strict plan version threshold must pass. Check returns its problems, or none. */
public interface StrictPlanVersionThresholdRule {
    List<String> check(StrictPlanVersionThreshold item);
}
