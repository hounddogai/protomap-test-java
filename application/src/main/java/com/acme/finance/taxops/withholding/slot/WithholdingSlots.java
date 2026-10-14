package com.acme.finance.taxops.withholding.slot;

public final class WithholdingSlots {
    private WithholdingSlots() {}

    /** Starts a withholding slot in status requested. */
    public static WithholdingSlot newWithholdingSlot(String code, String name) {
        return new WithholdingSlot(code, name, 0, 0.0, "", "", 0, "", 0.0, WithholdingSlotStatus.REQUESTED);
    }
}
