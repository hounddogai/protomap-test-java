package com.acme.finance.investor.capitalcall.milestone;

public final class GlobalCapitalCallSlots {
    private GlobalCapitalCallSlots() {}

    /** Starts a global capital call slot in status idle. */
    public static GlobalCapitalCallSlot newGlobalCapitalCallSlot(String code, String name) {
        return new GlobalCapitalCallSlot(code, name, 0, "", "", 0.0, 0, "", "", 0.0, GlobalCapitalCallSlotStatus.IDLE);
    }
}
