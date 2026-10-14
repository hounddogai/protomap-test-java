package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.List;

/** A rule a tiered plan version threshold must pass. Check returns its problems, or none. */
public interface TieredPlanVersionThresholdRule {
    List<String> check(TieredPlanVersionThreshold item);
}
