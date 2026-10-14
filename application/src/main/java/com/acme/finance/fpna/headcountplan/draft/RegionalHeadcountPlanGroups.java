package com.acme.finance.fpna.headcountplan.draft;

public final class RegionalHeadcountPlanGroups {
    private RegionalHeadcountPlanGroups() {}

    /** Starts a regional headcount plan group in status new. */
    public static RegionalHeadcountPlanGroup newRegionalHeadcountPlanGroup(String code, String title) {
        return new RegionalHeadcountPlanGroup(
                code,
                title,
                "",
                "",
                0.0,
                0,
                "",
                0,
                "",
                RegionalHeadcountPlanGroupStatus.NEW);
    }
}
