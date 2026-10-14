package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.List;

/** A rule a plan version profile must pass. Check returns its problems, or none. */
public interface PlanVersionProfileRule {
    List<String> check(PlanVersionProfile item);
}
