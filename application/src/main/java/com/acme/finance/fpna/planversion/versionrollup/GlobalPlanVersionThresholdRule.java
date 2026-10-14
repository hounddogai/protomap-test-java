package com.acme.finance.fpna.planversion.versionrollup;

import java.util.List;

/** A rule a global plan version threshold must pass. Check returns its problems, or none. */
public interface GlobalPlanVersionThresholdRule {
    List<String> check(GlobalPlanVersionThreshold item);
}
