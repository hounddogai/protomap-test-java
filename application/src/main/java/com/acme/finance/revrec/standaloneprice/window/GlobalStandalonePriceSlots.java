package com.acme.finance.revrec.standaloneprice.window;

public final class GlobalStandalonePriceSlots {
    private GlobalStandalonePriceSlots() {}

    /** Starts a global standalone price slot in status proposed. */
    public static GlobalStandalonePriceSlot newGlobalStandalonePriceSlot(String code, String name) {
        return new GlobalStandalonePriceSlot(code, name, 0.0, 0, "", 0.0, GlobalStandalonePriceSlotStatus.PROPOSED);
    }
}
