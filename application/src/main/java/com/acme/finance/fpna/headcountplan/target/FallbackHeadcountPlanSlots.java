package com.acme.finance.fpna.headcountplan.target;

public final class FallbackHeadcountPlanSlots {
    private FallbackHeadcountPlanSlots() {}

    /** Starts a fallback headcount plan slot in status planned. */
    public static FallbackHeadcountPlanSlot newFallbackHeadcountPlanSlot(String code, String name) {
        return new FallbackHeadcountPlanSlot(code, name, "", false, "", 0, FallbackHeadcountPlanSlotStatus.PLANNED);
    }
}
