package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureManifestEngines {
    private ExposureManifestEngines() {}

    public static ExposureManifestEngine defaultExposureManifestEngine(Registry flags) {
        return new ExposureManifestEngine(
                new ArrayList<>(List.of(
                        new MinimumExposureManifestAdjuster(17.7),
                        new RoundingExposureManifestAdjuster(1.0),
                        new CapExposureManifestAdjuster(48530.0),
                        new LabelExposureManifestAdjuster(new HashMap<>(Map.of("east", 1.02, "online", 1.27))),
                        new ExposureManifestBatchSizeOffsetAdjuster(0.44),
                        new FlaggedExposureManifestAdjuster(flags, "exposure-manifest-capped", -8.1))),
                new ArrayList<>(),
                3.6,
                16337.6);
    }
}
