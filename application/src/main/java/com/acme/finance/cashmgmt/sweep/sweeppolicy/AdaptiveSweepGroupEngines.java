package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveSweepGroupEngines {
    private AdaptiveSweepGroupEngines() {}

    public static AdaptiveSweepGroupEngine defaultAdaptiveSweepGroupEngine(Registry flags) {
        return new AdaptiveSweepGroupEngine(
                new ArrayList<>(List.of(
                        new TieredAdaptiveSweepGroupAdjuster(
                                new ArrayList<>(List.of(3609.0, 7166.0, 8110.0, 9541.0)),
                                new ArrayList<>(List.of(1.07, 1.0, 1.14, 1.11))),
                        new FlaggedAdaptiveSweepGroupAdjuster(flags, "adaptive-sweep-group-capped", 0.8),
                        new CapAdaptiveSweepGroupAdjuster(9532.0))),
                new ArrayList<>(),
                3.4,
                60661.4);
    }
}
