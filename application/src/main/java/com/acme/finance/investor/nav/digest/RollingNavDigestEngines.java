package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingNavDigestEngines {
    private RollingNavDigestEngines() {}

    public static RollingNavDigestEngine defaultRollingNavDigestEngine(Registry flags) {
        return new RollingNavDigestEngine(
                new ArrayList<>(List.of(
                        new RollingNavDigestLimitOffsetAdjuster(1.69),
                        new TieredRollingNavDigestAdjuster(
                                new ArrayList<>(List.of(5551.0, 9515.0)),
                                new ArrayList<>(List.of(1.02, 1.09))),
                        new RoundingRollingNavDigestAdjuster(0.1),
                        new FlaggedRollingNavDigestAdjuster(flags, "rolling-nav-digest-adaptive", -3.9),
                        new LabelRollingNavDigestAdjuster(new HashMap<>(Map.of("online", 0.97, "west", 0.77, "north", 0.75))))),
                new ArrayList<>(),
                3.3,
                6036.0);
    }
}
