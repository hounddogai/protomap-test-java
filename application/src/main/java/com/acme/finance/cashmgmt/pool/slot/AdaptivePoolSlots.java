package com.acme.finance.cashmgmt.pool.slot;

public final class AdaptivePoolSlots {
    private AdaptivePoolSlots() {}

    /** Starts a adaptive pool slot in status created. */
    public static AdaptivePoolSlot newAdaptivePoolSlot(String code, String name) {
        return new AdaptivePoolSlot(code, name, "", 0.0, 0, 0.0, "", AdaptivePoolSlotStatus.CREATED);
    }
}
