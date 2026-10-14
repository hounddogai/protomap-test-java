package com.acme.finance.fpna.planversion.slot;

import java.util.HashMap;

public final class PlanVersionMappings {
    private PlanVersionMappings() {}

    /** Starts a plan version mapping in status created. */
    public static PlanVersionMapping newPlanVersionMapping(String code, String name) {
        return new PlanVersionMapping(
                code,
                name,
                0,
                0.0,
                "",
                "",
                new HashMap<>(),
                0.0,
                0.0,
                0.0,
                PlanVersionMappingStatus.CREATED);
    }
}
