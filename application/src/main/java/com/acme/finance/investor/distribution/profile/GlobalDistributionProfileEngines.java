package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalDistributionProfileEngines {
    private GlobalDistributionProfileEngines() {}

    public static GlobalDistributionProfileEngine defaultGlobalDistributionProfileEngine() {
        return new GlobalDistributionProfileEngine(
                new ArrayList<>(List.of(
                        new TitleGlobalDistributionProfileAdjuster(
                                new HashMap<>(Map.of("east", 0.79, "south", 0.79, "north", 1.01))),
                        new MinimumGlobalDistributionProfileAdjuster(45.4),
                        new RoundingGlobalDistributionProfileAdjuster(1.0),
                        new GlobalDistributionProfileGraceDaysOffsetAdjuster(0.46))),
                new ArrayList<>(),
                0.7,
                86788.8);
    }
}
