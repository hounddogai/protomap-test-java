package com.acme.finance.cashmgmt.pool.template;

public final class PoolSlots {
    private PoolSlots() {}

    /** Starts a pool slot in status requested. */
    public static PoolSlot newPoolSlot(String code, String title) {
        return new PoolSlot(code, title, "", 0.0, 0, "", "", "", 0, "", PoolSlotStatus.REQUESTED);
    }
}
