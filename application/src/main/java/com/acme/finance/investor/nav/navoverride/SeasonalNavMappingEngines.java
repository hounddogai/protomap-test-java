package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalNavMappingEngines {
    private SeasonalNavMappingEngines() {}

    public static SeasonalNavMappingEngine defaultSeasonalNavMappingEngine(Registry flags) {
        return new SeasonalNavMappingEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalNavMappingAdjuster(flags, "seasonal-nav-mapping-primary", 7.7),
                        new CapSeasonalNavMappingAdjuster(37967.0),
                        new TieredSeasonalNavMappingAdjuster(
                                new ArrayList<>(List.of(3642.0, 7408.0)),
                                new ArrayList<>(List.of(1.0, 1.01))),
                        new PercentSeasonalNavMappingAdjuster(7.1),
                        new TitleSeasonalNavMappingAdjuster(new HashMap<>(Map.of("retail", 1.17, "west", 1.33))),
                        new SeasonalNavMappingStartsAtOffsetAdjuster(0.1))),
                new ArrayList<>(),
                2.5,
                42867.4);
    }
}
