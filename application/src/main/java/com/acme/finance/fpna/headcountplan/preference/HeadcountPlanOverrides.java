package com.acme.finance.fpna.headcountplan.preference;

public final class HeadcountPlanOverrides {
    private HeadcountPlanOverrides() {}

    /** Starts a headcount plan override in status planned. */
    public static HeadcountPlanOverride newHeadcountPlanOverride(String code, String name) {
        return new HeadcountPlanOverride(code, name, 0.0, 0, "", "", false, HeadcountPlanOverrideStatus.PLANNED);
    }
}
