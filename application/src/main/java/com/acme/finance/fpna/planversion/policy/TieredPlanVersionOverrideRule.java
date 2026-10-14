package com.acme.finance.fpna.planversion.policy;

import java.util.List;

/** A rule a tiered plan version override must pass. Check returns its problems, or none. */
public interface TieredPlanVersionOverrideRule {
    List<String> check(TieredPlanVersionOverride item);
}
