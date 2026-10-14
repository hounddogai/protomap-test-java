package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredExposureBundleEngines {
    private TieredExposureBundleEngines() {}

    public static TieredExposureBundleEngine defaultTieredExposureBundleEngine(Registry flags) {
        return new TieredExposureBundleEngine(
                new ArrayList<>(List.of(
                        new TieredTieredExposureBundleAdjuster(
                                new ArrayList<>(List.of(4011.0, 4299.0, 5293.0, 6742.0)),
                                new ArrayList<>(List.of(0.9, 0.88, 1.13, 1.17))),
                        new ChannelTieredExposureBundleAdjuster(new HashMap<>(Map.of("south", 0.72, "west", 0.75))),
                        new RoundingTieredExposureBundleAdjuster(0.05),
                        new FlaggedTieredExposureBundleAdjuster(flags, "tiered-exposure-bundle-rolling", 5.1),
                        new CapTieredExposureBundleAdjuster(25675.0))),
                new ArrayList<>(),
                0.2,
                16936.2);
    }
}
