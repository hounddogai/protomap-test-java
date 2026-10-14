package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveFilingManifestEngines {
    private AdaptiveFilingManifestEngines() {}

    public static AdaptiveFilingManifestEngine defaultAdaptiveFilingManifestEngine(Registry flags) {
        return new AdaptiveFilingManifestEngine(
                new ArrayList<>(List.of(
                        new AdaptiveFilingManifestEndsAtOffsetAdjuster(1.15),
                        new FlaggedAdaptiveFilingManifestAdjuster(flags, "adaptive-filing-manifest-manual", -5.8),
                        new RoundingAdaptiveFilingManifestAdjuster(0.5),
                        new PercentAdaptiveFilingManifestAdjuster(-5.5),
                        new CapAdaptiveFilingManifestAdjuster(12455.0))),
                new ArrayList<>(),
                4.9,
                19402.0);
    }
}
