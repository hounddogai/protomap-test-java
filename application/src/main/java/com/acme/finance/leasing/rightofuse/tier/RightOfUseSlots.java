package com.acme.finance.leasing.rightofuse.tier;

public final class RightOfUseSlots {
    private RightOfUseSlots() {}

    /** Starts a right of use slot in status open. */
    public static RightOfUseSlot newRightOfUseSlot(String code, String name) {
        return new RightOfUseSlot(code, name, 0, 0.0, 0.0, "", 0.0, RightOfUseSlotStatus.OPEN);
    }
}
