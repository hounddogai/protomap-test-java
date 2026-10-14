package com.acme.finance.leasing.rightofuse.plan;

public final class RollingRightOfUseSlots {
    private RollingRightOfUseSlots() {}

    /** Starts a rolling right of use slot in status created. */
    public static RollingRightOfUseSlot newRollingRightOfUseSlot(String code, String label) {
        return new RollingRightOfUseSlot(
                code,
                label,
                false,
                "",
                0.0,
                0.0,
                0.0,
                0.0,
                RollingRightOfUseSlotStatus.CREATED);
    }
}
