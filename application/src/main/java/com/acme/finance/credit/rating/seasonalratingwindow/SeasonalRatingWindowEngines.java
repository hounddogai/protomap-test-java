package com.acme.finance.credit.rating.seasonalratingwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalRatingWindowEngines {
    private SeasonalRatingWindowEngines() {}

    public static SeasonalRatingWindowEngine defaultSeasonalRatingWindowEngine() {
        return new SeasonalRatingWindowEngine(
                new ArrayList<>(List.of(
                        new CountrySeasonalRatingWindowAdjuster(new HashMap<>(Map.of("east", 0.82, "south", 1.0))),
                        new TieredSeasonalRatingWindowAdjuster(
                                new ArrayList<>(List.of(1596.0, 4046.0, 9673.0)),
                                new ArrayList<>(List.of(1.07, 1.04, 0.89))),
                        new RoundingSeasonalRatingWindowAdjuster(0.25))),
                new ArrayList<>(),
                2.5,
                34298.9);
    }
}
