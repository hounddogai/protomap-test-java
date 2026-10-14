package com.acme.finance.fpna.planversion.versionrollup;

import java.util.List;

/** A rule a legacy plan version rollup must pass. Check returns its problems, or none. */
public interface LegacyPlanVersionRollupRule {
    List<String> check(LegacyPlanVersionRollup item);
}
