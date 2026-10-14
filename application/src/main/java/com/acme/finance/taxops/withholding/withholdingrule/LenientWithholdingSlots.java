package com.acme.finance.taxops.withholding.withholdingrule;

public final class LenientWithholdingSlots {
    private LenientWithholdingSlots() {}

    /** Starts a lenient withholding slot in status requested. */
    public static LenientWithholdingSlot newLenientWithholdingSlot(String code, String label) {
        return new LenientWithholdingSlot(
                code,
                label,
                0.0,
                0,
                0.0,
                0,
                0.0,
                "",
                0,
                "",
                LenientWithholdingSlotStatus.REQUESTED);
    }
}
