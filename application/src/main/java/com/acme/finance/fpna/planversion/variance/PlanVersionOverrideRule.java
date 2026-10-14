package com.acme.finance.fpna.planversion.variance;

import java.util.List;

/** A rule a plan version override must pass. Check returns its problems, or none. */
public interface PlanVersionOverrideRule {
    List<String> check(PlanVersionOverride item);
}
