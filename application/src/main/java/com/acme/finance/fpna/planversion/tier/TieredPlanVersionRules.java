package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;

public final class TieredPlanVersionRules {
    private TieredPlanVersionRules() {}

    /** Starts a tiered plan version rule in status planned. */
    public static TieredPlanVersionRule newTieredPlanVersionRule(String code, String name) {
        return new TieredPlanVersionRule(
                code,
                name,
                false,
                new ArrayList<>(),
                0,
                0,
                0,
                "",
                "",
                TieredPlanVersionRuleStatus.PLANNED);
    }
}
