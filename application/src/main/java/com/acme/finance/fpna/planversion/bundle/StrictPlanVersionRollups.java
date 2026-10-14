package com.acme.finance.fpna.planversion.bundle;

import java.util.HashMap;

public final class StrictPlanVersionRollups {
    private StrictPlanVersionRollups() {}

    /** Starts a strict plan version rollup in status open. */
    public static StrictPlanVersionRollup newStrictPlanVersionRollup(String code, String label) {
        return new StrictPlanVersionRollup(
                code,
                label,
                new HashMap<>(),
                0.0,
                0.0,
                0,
                0,
                "",
                StrictPlanVersionRollupStatus.OPEN);
    }
}
