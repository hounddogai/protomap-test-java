package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ExposureBundleEngines {
    private ExposureBundleEngines() {}

    public static ExposureBundleEngine defaultExposureBundleEngine(Registry flags) {
        return new ExposureBundleEngine(
                new ArrayList<>(List.of(
                        new SegmentExposureBundleAdjuster(new HashMap<>(Map.of("retail", 1.02, "east", 1.33, "north", 0.87))),
                        new FlaggedExposureBundleAdjuster(flags, "exposure-bundle-strict", 2.7),
                        new CapExposureBundleAdjuster(1726.0),
                        new TieredExposureBundleAdjuster(
                                new ArrayList<>(List.of(5658.0, 5948.0)),
                                new ArrayList<>(List.of(1.11, 0.94))))),
                new ArrayList<>(),
                3.5,
                9281.0);
    }
}
