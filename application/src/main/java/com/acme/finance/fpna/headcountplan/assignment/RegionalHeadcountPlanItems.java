package com.acme.finance.fpna.headcountplan.assignment;

public final class RegionalHeadcountPlanItems {
    private RegionalHeadcountPlanItems() {}

    /** Starts a regional headcount plan item in status created. */
    public static RegionalHeadcountPlanItem newRegionalHeadcountPlanItem(String code, String label) {
        return new RegionalHeadcountPlanItem(
                code,
                label,
                "",
                false,
                0.0,
                0.0,
                false,
                RegionalHeadcountPlanItemStatus.CREATED);
    }
}
