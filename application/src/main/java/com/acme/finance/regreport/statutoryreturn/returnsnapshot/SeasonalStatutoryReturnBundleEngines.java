package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalStatutoryReturnBundleEngines {
    private SeasonalStatutoryReturnBundleEngines() {}

    public static SeasonalStatutoryReturnBundleEngine defaultSeasonalStatutoryReturnBundleEngine() {
        return new SeasonalStatutoryReturnBundleEngine(
                new ArrayList<>(List.of(
                        new TieredSeasonalStatutoryReturnBundleAdjuster(
                                new ArrayList<>(List.of(781.0, 1373.0, 8369.0)),
                                new ArrayList<>(List.of(1.19, 1.11, 0.95))),
                        new MinimumSeasonalStatutoryReturnBundleAdjuster(12.0),
                        new PercentSeasonalStatutoryReturnBundleAdjuster(-13.9))),
                new ArrayList<>(),
                1.0,
                77582.1);
    }
}
