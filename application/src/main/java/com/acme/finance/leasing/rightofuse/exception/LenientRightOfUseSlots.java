package com.acme.finance.leasing.rightofuse.exception;

public final class LenientRightOfUseSlots {
    private LenientRightOfUseSlots() {}

    /** Starts a lenient right of use slot in status idle. */
    public static LenientRightOfUseSlot newLenientRightOfUseSlot(String code, String title) {
        return new LenientRightOfUseSlot(
                code,
                title,
                0.0,
                "",
                "",
                0,
                "",
                0,
                "",
                0.0,
                0,
                LenientRightOfUseSlotStatus.IDLE);
    }
}
