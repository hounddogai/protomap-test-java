package com.acme.finance.taxops.withholding.milestone;

public final class StrictWithholdingSlots {
    private StrictWithholdingSlots() {}

    /** Starts a strict withholding slot in status idle. */
    public static StrictWithholdingSlot newStrictWithholdingSlot(String code, String label) {
        return new StrictWithholdingSlot(code, label, 0.0, 0, 0, StrictWithholdingSlotStatus.IDLE);
    }
}
