package com.acme.finance.fpna.planversion.profile;

import java.util.List;

/** A rule a capped plan version profile must pass. Check returns its problems, or none. */
public interface CappedPlanVersionProfileRule {
    List<String> check(CappedPlanVersionProfile item);
}
