package com.acme.finance.revrec.standaloneprice.target;

public final class StandalonePriceMappings {
    private StandalonePriceMappings() {}

    /** Starts a standalone price mapping in status open. */
    public static StandalonePriceMapping newStandalonePriceMapping(String code, String title) {
        return new StandalonePriceMapping(code, title, 0.0, "", 0.0, "", 0, "", "", StandalonePriceMappingStatus.OPEN);
    }
}
