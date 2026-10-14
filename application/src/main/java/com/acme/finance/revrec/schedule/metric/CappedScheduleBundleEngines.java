package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedScheduleBundleEngines {
    private CappedScheduleBundleEngines() {}

    public static CappedScheduleBundleEngine defaultCappedScheduleBundleEngine(Registry flags) {
        return new CappedScheduleBundleEngine(
                new ArrayList<>(List.of(
                        new MinimumCappedScheduleBundleAdjuster(7.1),
                        new TieredCappedScheduleBundleAdjuster(
                                new ArrayList<>(List.of(3031.0, 7801.0, 8757.0)),
                                new ArrayList<>(List.of(0.89, 1.16, 1.1))),
                        new CappedScheduleBundleRevisionOffsetAdjuster(0.4),
                        new RoundingCappedScheduleBundleAdjuster(0.25),
                        new PercentCappedScheduleBundleAdjuster(-20.4),
                        new FlaggedCappedScheduleBundleAdjuster(flags, "capped-schedule-bundle-global", 2.2))),
                new ArrayList<>(),
                0.0,
                29189.5);
    }
}
