package com.acme.finance.fpna.headcountplan.recorditem;

public final class HeadcountPlanSlots {
    private HeadcountPlanSlots() {}

    /** Starts a headcount plan slot in status draft. */
    public static HeadcountPlanSlot newHeadcountPlanSlot(String code, String title) {
        return new HeadcountPlanSlot(code, title, "", false, 0.0, 0.0, false, "", 0, "", HeadcountPlanSlotStatus.DRAFT);
    }
}
