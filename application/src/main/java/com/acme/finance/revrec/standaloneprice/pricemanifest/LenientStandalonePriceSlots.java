package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.HashMap;

public final class LenientStandalonePriceSlots {
    private LenientStandalonePriceSlots() {}

    /** Starts a lenient standalone price slot in status created. */
    public static LenientStandalonePriceSlot newLenientStandalonePriceSlot(String code, String label) {
        return new LenientStandalonePriceSlot(
                code,
                label,
                "",
                0.0,
                0.0,
                0.0,
                "",
                0.0,
                0,
                "",
                new HashMap<>(),
                LenientStandalonePriceSlotStatus.CREATED);
    }
}
