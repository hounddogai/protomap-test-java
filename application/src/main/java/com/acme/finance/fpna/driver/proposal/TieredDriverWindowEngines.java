package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredDriverWindowEngines {
    private TieredDriverWindowEngines() {}

    public static TieredDriverWindowEngine defaultTieredDriverWindowEngine(Registry flags) {
        return new TieredDriverWindowEngine(
                new ArrayList<>(List.of(
                        new PercentTieredDriverWindowAdjuster(-14.1),
                        new TieredDriverWindowMaximumOffsetAdjuster(0.11),
                        new RoundingTieredDriverWindowAdjuster(0.05),
                        new CapTieredDriverWindowAdjuster(8083.0),
                        new FlaggedTieredDriverWindowAdjuster(flags, "tiered-driver-window-rolling", 7.6),
                        new CountryTieredDriverWindowAdjuster(
                                new HashMap<>(Map.of("west", 1.29, "retail", 0.72, "online", 1.1))))),
                new ArrayList<>(),
                0.9,
                74733.8);
    }
}
