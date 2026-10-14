package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalCovenantPreferenceEngines {
    private SeasonalCovenantPreferenceEngines() {}

    public static SeasonalCovenantPreferenceEngine defaultSeasonalCovenantPreferenceEngine(Registry flags) {
        return new SeasonalCovenantPreferenceEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalCovenantPreferenceAdjuster(flags, "seasonal-covenant-preference-seasonal", -0.4),
                        new TieredSeasonalCovenantPreferenceAdjuster(
                                new ArrayList<>(List.of(2708.0, 3209.0)),
                                new ArrayList<>(List.of(1.08, 1.2))),
                        new PercentSeasonalCovenantPreferenceAdjuster(-6.3),
                        new SeasonalCovenantPreferenceLimitOffsetAdjuster(0.12))),
                new ArrayList<>(),
                1.7,
                10807.3);
    }
}
