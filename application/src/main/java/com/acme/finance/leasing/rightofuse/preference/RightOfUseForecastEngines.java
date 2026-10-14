package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RightOfUseForecastEngines {
    private RightOfUseForecastEngines() {}

    public static RightOfUseForecastEngine defaultRightOfUseForecastEngine(Registry flags) {
        return new RightOfUseForecastEngine(
                new ArrayList<>(List.of(
                        new NameRightOfUseForecastAdjuster(new HashMap<>(Map.of("west", 0.75, "central", 1.14))),
                        new FlaggedRightOfUseForecastAdjuster(flags, "right-of-use-forecast-regional", 3.0),
                        new TieredRightOfUseForecastAdjuster(
                                new ArrayList<>(List.of(2249.0, 4309.0, 5566.0, 6094.0)),
                                new ArrayList<>(List.of(1.0, 1.01, 0.9, 1.12))),
                        new RoundingRightOfUseForecastAdjuster(0.1),
                        new MinimumRightOfUseForecastAdjuster(17.7))),
                new ArrayList<>(),
                1.2,
                39108.9);
    }
}
