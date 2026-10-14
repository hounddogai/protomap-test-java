package com.acme.finance.fpna.planversion.profile;

import java.util.HashMap;

public final class CappedPlanVersionProfiles {
    private CappedPlanVersionProfiles() {}

    /** Starts a capped plan version profile in status proposed. */
    public static CappedPlanVersionProfile newCappedPlanVersionProfile(String code, String label) {
        return new CappedPlanVersionProfile(
                code,
                label,
                "",
                0.0,
                0,
                new HashMap<>(),
                0.0,
                0.0,
                0.0,
                CappedPlanVersionProfileStatus.PROPOSED);
    }
}
