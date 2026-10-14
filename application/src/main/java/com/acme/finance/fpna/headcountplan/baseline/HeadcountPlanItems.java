package com.acme.finance.fpna.headcountplan.baseline;

public final class HeadcountPlanItems {
    private HeadcountPlanItems() {}

    /** Starts a headcount plan item in status draft. */
    public static HeadcountPlanItem newHeadcountPlanItem(String code, String title) {
        return new HeadcountPlanItem(code, title, 0.0, "", 0.0, "", "", 0.0, 0.0, 0.0, HeadcountPlanItemStatus.DRAFT);
    }
}
