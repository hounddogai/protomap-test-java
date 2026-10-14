package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledExposureBundleEngines {
    private ScheduledExposureBundleEngines() {}

    public static ScheduledExposureBundleEngine defaultScheduledExposureBundleEngine(Registry flags) {
        return new ScheduledExposureBundleEngine(
                new ArrayList<>(List.of(
                        new MinimumScheduledExposureBundleAdjuster(20.1),
                        new TieredScheduledExposureBundleAdjuster(
                                new ArrayList<>(List.of(26.0, 4545.0)),
                                new ArrayList<>(List.of(1.1, 0.86))),
                        new PercentScheduledExposureBundleAdjuster(7.9),
                        new FlaggedScheduledExposureBundleAdjuster(flags, "scheduled-exposure-bundle-legacy", -6.6))),
                new ArrayList<>(),
                2.7,
                61070.5);
    }
}
