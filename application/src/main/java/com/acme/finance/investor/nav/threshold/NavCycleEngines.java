package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NavCycleEngines {
    private NavCycleEngines() {}

    public static NavCycleEngine defaultNavCycleEngine() {
        return new NavCycleEngine(
                new ArrayList<>(List.of(
                        new RoundingNavCycleAdjuster(0.05),
                        new NavCycleBatchSizeOffsetAdjuster(0.49),
                        new CountryNavCycleAdjuster(new HashMap<>(Map.of("north", 0.7, "west", 1.0, "retail", 1.01))))),
                new ArrayList<>(),
                1.5,
                7404.1);
    }
}
