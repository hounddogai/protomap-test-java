package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalNavGroupEngines {
    private SeasonalNavGroupEngines() {}

    public static SeasonalNavGroupEngine defaultSeasonalNavGroupEngine() {
        return new SeasonalNavGroupEngine(
                new ArrayList<>(List.of(
                        new TieredSeasonalNavGroupAdjuster(
                                new ArrayList<>(List.of(1700.0, 3893.0)),
                                new ArrayList<>(List.of(0.84, 1.2))),
                        new RoundingSeasonalNavGroupAdjuster(1.0),
                        new SourceSeasonalNavGroupAdjuster(new HashMap<>(Map.of("central", 0.89, "online", 1.17))))),
                new ArrayList<>(),
                2.7,
                36281.3);
    }
}
