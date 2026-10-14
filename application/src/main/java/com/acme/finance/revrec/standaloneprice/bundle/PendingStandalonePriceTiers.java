package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;

public final class PendingStandalonePriceTiers {
    private PendingStandalonePriceTiers() {}

    /** Starts a pending standalone price tier in status new. */
    public static PendingStandalonePriceTier newPendingStandalonePriceTier(String code, String title) {
        return new PendingStandalonePriceTier(
                code,
                title,
                new ArrayList<>(),
                "",
                "",
                "",
                "",
                "",
                "",
                0,
                PendingStandalonePriceTierStatus.NEW);
    }
}
