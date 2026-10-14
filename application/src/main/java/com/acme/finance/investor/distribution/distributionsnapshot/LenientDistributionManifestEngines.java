package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientDistributionManifestEngines {
    private LenientDistributionManifestEngines() {}

    public static LenientDistributionManifestEngine defaultLenientDistributionManifestEngine() {
        return new LenientDistributionManifestEngine(
                new ArrayList<>(List.of(
                        new CapLenientDistributionManifestAdjuster(9242.0),
                        new LenientDistributionManifestExpiresAtOffsetAdjuster(0.11),
                        new TitleLenientDistributionManifestAdjuster(new HashMap<>(Map.of("north", 1.3))))),
                new ArrayList<>(),
                4.2,
                78157.0);
    }
}
