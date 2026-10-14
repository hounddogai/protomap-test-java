package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveCreditLineManifestEngines {
    private AdaptiveCreditLineManifestEngines() {}

    public static AdaptiveCreditLineManifestEngine defaultAdaptiveCreditLineManifestEngine(Registry flags) {
        return new AdaptiveCreditLineManifestEngine(
                new ArrayList<>(List.of(
                        new MinimumAdaptiveCreditLineManifestAdjuster(19.1),
                        new AdaptiveCreditLineManifestExpiresAtOffsetAdjuster(1.5),
                        new TieredAdaptiveCreditLineManifestAdjuster(
                                new ArrayList<>(List.of(1220.0, 6202.0)),
                                new ArrayList<>(List.of(0.96, 0.98))),
                        new FlaggedAdaptiveCreditLineManifestAdjuster(flags, "adaptive-credit-line-manifest-pending", -5.7),
                        new SegmentAdaptiveCreditLineManifestAdjuster(new HashMap<>(Map.of("east", 0.84, "retail", 1.19))))),
                new ArrayList<>(),
                4.8,
                75034.6);
    }
}
