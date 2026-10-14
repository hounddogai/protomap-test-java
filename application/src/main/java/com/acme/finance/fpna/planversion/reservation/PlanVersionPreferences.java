package com.acme.finance.fpna.planversion.reservation;

public final class PlanVersionPreferences {
    private PlanVersionPreferences() {}

    /** Starts a plan version preference in status created. */
    public static PlanVersionPreference newPlanVersionPreference(String code, String name) {
        return new PlanVersionPreference(code, name, "", 0, 0, 0.0, PlanVersionPreferenceStatus.CREATED);
    }
}
