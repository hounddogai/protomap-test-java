package com.acme.finance.revrec.standaloneprice.pricemanifest;

public final class LenientStandalonePriceManifests {
    private LenientStandalonePriceManifests() {}

    /** Starts a lenient standalone price manifest in status created. */
    public static LenientStandalonePriceManifest newLenientStandalonePriceManifest(String code, String label) {
        return new LenientStandalonePriceManifest(
                code,
                label,
                0,
                0.0,
                0.0,
                "",
                "",
                0.0,
                LenientStandalonePriceManifestStatus.CREATED);
    }
}
