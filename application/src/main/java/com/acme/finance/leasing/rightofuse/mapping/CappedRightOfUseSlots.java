package com.acme.finance.leasing.rightofuse.mapping;

public final class CappedRightOfUseSlots {
    private CappedRightOfUseSlots() {}

    /** Starts a capped right of use slot in status new. */
    public static CappedRightOfUseSlot newCappedRightOfUseSlot(String code, String label) {
        return new CappedRightOfUseSlot(code, label, 0, 0, "", "", "", 0.0, "", 0.0, CappedRightOfUseSlotStatus.NEW);
    }
}
