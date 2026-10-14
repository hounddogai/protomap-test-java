package com.acme.finance.revrec.standaloneprice.ledger;

public final class StandalonePriceOverrides {
    private StandalonePriceOverrides() {}

    /** Starts a standalone price override in status requested. */
    public static StandalonePriceOverride newStandalonePriceOverride(String code, String title) {
        return new StandalonePriceOverride(code, title, 0, 0, 0, 0.0, "", "", StandalonePriceOverrideStatus.REQUESTED);
    }
}
