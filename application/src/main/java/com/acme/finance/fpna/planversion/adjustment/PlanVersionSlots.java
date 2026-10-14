package com.acme.finance.fpna.planversion.adjustment;

public final class PlanVersionSlots {
    private PlanVersionSlots() {}

    /** Starts a plan version slot in status draft. */
    public static PlanVersionSlot newPlanVersionSlot(String code, String label) {
        return new PlanVersionSlot(code, label, "", 0.0, 0.0, PlanVersionSlotStatus.DRAFT);
    }
}
