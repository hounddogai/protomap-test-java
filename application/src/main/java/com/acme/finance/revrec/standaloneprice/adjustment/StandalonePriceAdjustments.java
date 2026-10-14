package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.HashMap;

public final class StandalonePriceAdjustments {
    private StandalonePriceAdjustments() {}

    /** Starts a standalone price adjustment in status requested. */
    public static StandalonePriceAdjustment newStandalonePriceAdjustment(String code, String label) {
        return new StandalonePriceAdjustment(
                code,
                label,
                "",
                new HashMap<>(),
                0,
                "",
                StandalonePriceAdjustmentStatus.REQUESTED);
    }
}
