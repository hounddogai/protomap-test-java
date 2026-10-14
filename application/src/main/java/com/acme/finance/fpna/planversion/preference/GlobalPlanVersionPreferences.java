package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.HashMap;

public final class GlobalPlanVersionPreferences {
    private GlobalPlanVersionPreferences() {}

    /** Starts a global plan version preference in status created. */
    public static GlobalPlanVersionPreference newGlobalPlanVersionPreference(String code, String name) {
        return new GlobalPlanVersionPreference(
                code,
                name,
                "",
                0,
                0,
                0.0,
                new ArrayList<>(),
                "",
                new HashMap<>(),
                0.0,
                0.0,
                GlobalPlanVersionPreferenceStatus.CREATED);
    }
}
