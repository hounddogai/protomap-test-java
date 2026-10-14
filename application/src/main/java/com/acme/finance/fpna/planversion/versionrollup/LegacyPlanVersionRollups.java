package com.acme.finance.fpna.planversion.versionrollup;

public final class LegacyPlanVersionRollups {
    private LegacyPlanVersionRollups() {}

    /** Starts a legacy plan version rollup in status open. */
    public static LegacyPlanVersionRollup newLegacyPlanVersionRollup(String code, String name) {
        return new LegacyPlanVersionRollup(code, name, 0.0, "", "", 0.0, "", 0, "", LegacyPlanVersionRollupStatus.OPEN);
    }
}
