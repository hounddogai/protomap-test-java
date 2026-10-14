package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyExposureBundleEngines {
    private LegacyExposureBundleEngines() {}

    public static LegacyExposureBundleEngine defaultLegacyExposureBundleEngine(Registry flags) {
        return new LegacyExposureBundleEngine(
                new ArrayList<>(List.of(
                        new PercentLegacyExposureBundleAdjuster(4.2),
                        new MinimumLegacyExposureBundleAdjuster(12.6),
                        new FlaggedLegacyExposureBundleAdjuster(flags, "legacy-exposure-bundle-weighted", -7.2),
                        new LegacyExposureBundlePriorityOffsetAdjuster(0.32))),
                new ArrayList<>(),
                1.9,
                22414.9);
    }
}
