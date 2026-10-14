package com.acme.finance.revrec.standaloneprice.quota;

public final class StandalonePriceTiers {
    private StandalonePriceTiers() {}

    /** Starts a standalone price tier in status draft. */
    public static StandalonePriceTier newStandalonePriceTier(String code, String name) {
        return new StandalonePriceTier(code, name, "", "", "", 0, 0, "", "", "", StandalonePriceTierStatus.DRAFT);
    }
}
