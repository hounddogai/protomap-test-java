package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientStandalonePriceManifestEngines {
    private LenientStandalonePriceManifestEngines() {}

    public static LenientStandalonePriceManifestEngine defaultLenientStandalonePriceManifestEngine(Registry flags) {
        return new LenientStandalonePriceManifestEngine(
                new ArrayList<>(List.of(
                        new RoundingLenientStandalonePriceManifestAdjuster(0.25),
                        new CapLenientStandalonePriceManifestAdjuster(43313.0),
                        new MinimumLenientStandalonePriceManifestAdjuster(19.3),
                        new FlaggedLenientStandalonePriceManifestAdjuster(
                                flags,
                                "lenient-standalone-price-manifest-manual",
                                6.1),
                        new LenientStandalonePriceManifestThresholdOffsetAdjuster(0.45),
                        new PercentLenientStandalonePriceManifestAdjuster(-16.2))),
                new ArrayList<>(),
                1.8,
                20258.5);
    }
}
