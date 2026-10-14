package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.HashMap;

public final class ManualHeadcountPlanPreferences {
    private ManualHeadcountPlanPreferences() {}

    /** Starts a manual headcount plan preference in status idle. */
    public static ManualHeadcountPlanPreference newManualHeadcountPlanPreference(String code, String title) {
        return new ManualHeadcountPlanPreference(
                code,
                title,
                false,
                "",
                new HashMap<>(),
                0,
                "",
                "",
                ManualHeadcountPlanPreferenceStatus.IDLE);
    }
}
