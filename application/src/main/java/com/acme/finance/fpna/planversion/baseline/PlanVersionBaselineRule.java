package com.acme.finance.fpna.planversion.baseline;

import java.util.List;

/** A rule a plan version baseline must pass. Check returns its problems, or none. */
public interface PlanVersionBaselineRule {
    List<String> check(PlanVersionBaseline item);
}
