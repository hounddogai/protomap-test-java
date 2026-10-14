package com.acme.finance.fpna.headcountplan.target;

public final class HeadcountPlanTargets {
    private HeadcountPlanTargets() {}

    /** Starts a headcount plan target in status created. */
    public static HeadcountPlanTarget newHeadcountPlanTarget(String code, String title) {
        return new HeadcountPlanTarget(code, title, 0.0, 0, false, "", 0, 0, 0.0, 0, HeadcountPlanTargetStatus.CREATED);
    }
}
