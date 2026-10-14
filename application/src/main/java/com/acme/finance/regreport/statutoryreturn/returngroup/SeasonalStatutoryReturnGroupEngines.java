package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalStatutoryReturnGroupEngines {
    private SeasonalStatutoryReturnGroupEngines() {}

    public static SeasonalStatutoryReturnGroupEngine defaultSeasonalStatutoryReturnGroupEngine(Registry flags) {
        return new SeasonalStatutoryReturnGroupEngine(
                new ArrayList<>(List.of(
                        new SeasonalStatutoryReturnGroupCreatedAtOffsetAdjuster(1.27),
                        new RoundingSeasonalStatutoryReturnGroupAdjuster(1.0),
                        new LocaleSeasonalStatutoryReturnGroupAdjuster(new HashMap<>(Map.of("east", 1.09))),
                        new TieredSeasonalStatutoryReturnGroupAdjuster(
                                new ArrayList<>(List.of(451.0, 7420.0)),
                                new ArrayList<>(List.of(1.03, 1.09))),
                        new PercentSeasonalStatutoryReturnGroupAdjuster(17.9),
                        new FlaggedSeasonalStatutoryReturnGroupAdjuster(flags, "seasonal-statutory-return-group-legacy", -0.1))),
                new ArrayList<>(),
                1.9,
                78847.1);
    }
}
