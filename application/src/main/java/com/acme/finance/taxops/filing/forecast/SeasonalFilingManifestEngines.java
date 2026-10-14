package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalFilingManifestEngines {
    private SeasonalFilingManifestEngines() {}

    public static SeasonalFilingManifestEngine defaultSeasonalFilingManifestEngine(Registry flags) {
        return new SeasonalFilingManifestEngine(
                new ArrayList<>(List.of(
                        new SeasonalFilingManifestDurationMinutesOffsetAdjuster(0.89),
                        new PercentSeasonalFilingManifestAdjuster(-23.6),
                        new FlaggedSeasonalFilingManifestAdjuster(flags, "seasonal-filing-manifest-rolling", -1.4))),
                new ArrayList<>(),
                2.9,
                32778.8);
    }
}
