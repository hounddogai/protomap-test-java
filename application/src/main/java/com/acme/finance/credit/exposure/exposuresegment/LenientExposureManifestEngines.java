package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientExposureManifestEngines {
    private LenientExposureManifestEngines() {}

    public static LenientExposureManifestEngine defaultLenientExposureManifestEngine(Registry flags) {
        return new LenientExposureManifestEngine(
                new ArrayList<>(List.of(
                        new NameLenientExposureManifestAdjuster(new HashMap<>(Map.of("west", 1.32, "south", 0.75))),
                        new LenientExposureManifestExposureOffsetAdjuster(1.15),
                        new CapLenientExposureManifestAdjuster(42904.0),
                        new MinimumLenientExposureManifestAdjuster(27.4),
                        new FlaggedLenientExposureManifestAdjuster(flags, "lenient-exposure-manifest-pending", -4.8))),
                new ArrayList<>(),
                2.8,
                15675.7);
    }
}
