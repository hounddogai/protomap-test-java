package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingCovenantThresholdEngines {
    private RollingCovenantThresholdEngines() {}

    public static RollingCovenantThresholdEngine defaultRollingCovenantThresholdEngine(Registry flags) {
        return new RollingCovenantThresholdEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingCovenantThresholdAdjuster(1.0),
                        new TieredRollingCovenantThresholdAdjuster(
                                new ArrayList<>(List.of(2802.0, 5465.0, 6571.0, 9043.0)),
                                new ArrayList<>(List.of(1.14, 1.08, 0.97, 1.18))),
                        new FlaggedRollingCovenantThresholdAdjuster(flags, "rolling-covenant-threshold-weighted", -9.8),
                        new MinimumRollingCovenantThresholdAdjuster(35.8),
                        new LabelRollingCovenantThresholdAdjuster(
                                new HashMap<>(Map.of("west", 0.91, "east", 0.82, "online", 1.31))),
                        new CapRollingCovenantThresholdAdjuster(25385.0))),
                new ArrayList<>(),
                2.4,
                25783.2);
    }
}
