package com.acme.finance.fpna.planversion.slot;

import java.util.List;

/** A rule a plan version mapping must pass. Check returns its problems, or none. */
public interface PlanVersionMappingRule {
    List<String> check(PlanVersionMapping item);
}
