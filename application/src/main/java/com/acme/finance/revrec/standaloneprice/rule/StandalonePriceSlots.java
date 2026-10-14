package com.acme.finance.revrec.standaloneprice.rule;

public final class StandalonePriceSlots {
    private StandalonePriceSlots() {}

    /** Starts a standalone price slot in status planned. */
    public static StandalonePriceSlot newStandalonePriceSlot(String code, String name) {
        return new StandalonePriceSlot(code, name, "", 0.0, "", "", StandalonePriceSlotStatus.PLANNED);
    }
}
