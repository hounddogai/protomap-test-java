package com.acme.finance.fpna.headcountplan.planbundle;

public final class HeadcountPlanGroups {
    private HeadcountPlanGroups() {}

    /** Starts a headcount plan group in status new. */
    public static HeadcountPlanGroup newHeadcountPlanGroup(String code, String label) {
        return new HeadcountPlanGroup(code, label, 0.0, "", 0, 0, 0.0, 0, "", HeadcountPlanGroupStatus.NEW);
    }
}
