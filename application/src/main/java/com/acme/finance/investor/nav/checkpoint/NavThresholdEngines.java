package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavThresholdEngines {
    private NavThresholdEngines() {}

    public static NavThresholdEngine defaultNavThresholdEngine(Registry flags) {
        return new NavThresholdEngine(
                new ArrayList<>(List.of(
                        new PercentNavThresholdAdjuster(-2.6),
                        new CountryNavThresholdAdjuster(new HashMap<>(Map.of("west", 1.13, "online", 0.91))),
                        new FlaggedNavThresholdAdjuster(flags, "nav-threshold-scheduled", 2.0),
                        new MinimumNavThresholdAdjuster(43.1),
                        new CapNavThresholdAdjuster(13773.0))),
                new ArrayList<>(),
                2.9,
                56472.0);
    }
}
