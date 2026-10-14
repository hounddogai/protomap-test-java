package com.acme.finance.fpna.planversion.slot;

import java.util.HashMap;

public final class ScheduledPlanVersionRollups {
    private ScheduledPlanVersionRollups() {}

    /** Starts a scheduled plan version rollup in status idle. */
    public static ScheduledPlanVersionRollup newScheduledPlanVersionRollup(String code, String label) {
        return new ScheduledPlanVersionRollup(
                code,
                label,
                false,
                0,
                new HashMap<>(),
                0.0,
                0.0,
                0,
                ScheduledPlanVersionRollupStatus.IDLE);
    }
}
