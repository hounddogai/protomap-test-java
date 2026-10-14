package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseManifestEngines {
    private RightOfUseManifestEngines() {}

    public static RightOfUseManifestEngine defaultRightOfUseManifestEngine(Registry flags) {
        return new RightOfUseManifestEngine(
                new ArrayList<>(List.of(
                        new MinimumRightOfUseManifestAdjuster(27.8),
                        new PercentRightOfUseManifestAdjuster(16.2),
                        new RoundingRightOfUseManifestAdjuster(0.1),
                        new TieredRightOfUseManifestAdjuster(
                                new ArrayList<>(List.of(1059.0, 8978.0, 9216.0)),
                                new ArrayList<>(List.of(1.18, 1.17, 1.1))),
                        new FlaggedRightOfUseManifestAdjuster(flags, "right-of-use-manifest-strict", 5.1),
                        new LocaleRightOfUseManifestAdjuster(
                                new HashMap<>(Map.of("north", 1.03, "east", 0.87, "central", 0.77))))),
                new ArrayList<>(),
                0.2,
                82393.9);
    }
}
