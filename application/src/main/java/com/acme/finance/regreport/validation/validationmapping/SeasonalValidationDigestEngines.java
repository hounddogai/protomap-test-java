package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalValidationDigestEngines {
    private SeasonalValidationDigestEngines() {}

    public static SeasonalValidationDigestEngine defaultSeasonalValidationDigestEngine(Registry flags) {
        return new SeasonalValidationDigestEngine(
                new ArrayList<>(List.of(
                        new RegionSeasonalValidationDigestAdjuster(new HashMap<>(Map.of("north", 1.26, "online", 0.75))),
                        new TieredSeasonalValidationDigestAdjuster(
                                new ArrayList<>(List.of(1303.0, 2941.0)),
                                new ArrayList<>(List.of(1.0, 0.97))),
                        new SeasonalValidationDigestRatioOffsetAdjuster(0.62),
                        new CapSeasonalValidationDigestAdjuster(9543.0),
                        new FlaggedSeasonalValidationDigestAdjuster(flags, "seasonal-validation-digest-default", 2.0),
                        new RoundingSeasonalValidationDigestAdjuster(5.0))),
                new ArrayList<>(),
                1.4,
                10316.8);
    }
}
