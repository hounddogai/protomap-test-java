package com.acme.finance.fpna.headcountplan.target;

public final class HeadcountPlanRollups {
    private HeadcountPlanRollups() {}

    /** Starts a headcount plan rollup in status draft. */
    public static HeadcountPlanRollup newHeadcountPlanRollup(String code, String label) {
        return new HeadcountPlanRollup(code, label, "", 0, false, 0.0, HeadcountPlanRollupStatus.DRAFT);
    }
}
