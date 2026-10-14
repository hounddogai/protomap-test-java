package com.acme.finance.revrec.standaloneprice.bundle;

public final class StandalonePriceBundles {
    private StandalonePriceBundles() {}

    /** Starts a standalone price bundle in status created. */
    public static StandalonePriceBundle newStandalonePriceBundle(String code, String title) {
        return new StandalonePriceBundle(
                code,
                title,
                0,
                false,
                "",
                "",
                0.0,
                0.0,
                0.0,
                StandalonePriceBundleStatus.CREATED);
    }
}
