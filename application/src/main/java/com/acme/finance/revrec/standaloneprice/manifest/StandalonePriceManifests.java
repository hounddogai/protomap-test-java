package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.ArrayList;

public final class StandalonePriceManifests {
    private StandalonePriceManifests() {}

    /** Starts a standalone price manifest in status created. */
    public static StandalonePriceManifest newStandalonePriceManifest(String code, String title) {
        return new StandalonePriceManifest(
                code,
                title,
                0,
                0,
                0.0,
                new ArrayList<>(),
                0,
                0.0,
                0.0,
                "",
                StandalonePriceManifestStatus.CREATED);
    }
}
