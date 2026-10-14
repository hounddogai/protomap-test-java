package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;

public final class AdaptiveStandalonePriceBundles {
    private AdaptiveStandalonePriceBundles() {}

    /** Starts a adaptive standalone price bundle in status created. */
    public static AdaptiveStandalonePriceBundle newAdaptiveStandalonePriceBundle(String code, String label) {
        return new AdaptiveStandalonePriceBundle(
                code,
                label,
                "",
                "",
                new ArrayList<>(),
                0.0,
                AdaptiveStandalonePriceBundleStatus.CREATED);
    }
}
