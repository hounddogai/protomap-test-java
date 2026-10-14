package com.acme.finance.cashmgmt.sweep.review;

public final class GlobalSweepSlots {
    private GlobalSweepSlots() {}

    /** Starts a global sweep slot in status idle. */
    public static GlobalSweepSlot newGlobalSweepSlot(String code, String name) {
        return new GlobalSweepSlot(code, name, "", "", 0.0, 0, GlobalSweepSlotStatus.IDLE);
    }
}
