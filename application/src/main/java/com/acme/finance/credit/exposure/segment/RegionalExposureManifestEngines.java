package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalExposureManifestEngines {
    private RegionalExposureManifestEngines() {}

    public static RegionalExposureManifestEngine defaultRegionalExposureManifestEngine(Registry flags) {
        return new RegionalExposureManifestEngine(
                new ArrayList<>(List.of(
                        new LabelRegionalExposureManifestAdjuster(new HashMap<>(Map.of("north", 1.12, "west", 1.33))),
                        new FlaggedRegionalExposureManifestAdjuster(flags, "regional-exposure-manifest-strict", -9.6),
                        new CapRegionalExposureManifestAdjuster(41280.0),
                        new PercentRegionalExposureManifestAdjuster(14.6))),
                new ArrayList<>(),
                2.7,
                10668.0);
    }
}
