package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictStatutoryReturnForecastEngines {
    private StrictStatutoryReturnForecastEngines() {}

    public static StrictStatutoryReturnForecastEngine defaultStrictStatutoryReturnForecastEngine(Registry flags) {
        return new StrictStatutoryReturnForecastEngine(
                new ArrayList<>(List.of(
                        new FlaggedStrictStatutoryReturnForecastAdjuster(
                                flags,
                                "strict-statutory-return-forecast-default",
                                -7.0),
                        new MinimumStrictStatutoryReturnForecastAdjuster(28.2),
                        new RoundingStrictStatutoryReturnForecastAdjuster(0.25),
                        new CountryStrictStatutoryReturnForecastAdjuster(new HashMap<>(Map.of("central", 1.18, "north", 1.19))))),
                new ArrayList<>(),
                0.1,
                21973.3);
    }
}
