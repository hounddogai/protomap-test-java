package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyFilingThresholdEngines {
    private LegacyFilingThresholdEngines() {}

    public static LegacyFilingThresholdEngine defaultLegacyFilingThresholdEngine() {
        return new LegacyFilingThresholdEngine(
                new ArrayList<>(List.of(
                        new RoundingLegacyFilingThresholdAdjuster(0.25),
                        new LegacyFilingThresholdFloorValueOffsetAdjuster(0.24),
                        new PercentLegacyFilingThresholdAdjuster(-7.3),
                        new CountryLegacyFilingThresholdAdjuster(new HashMap<>(Map.of("north", 0.96, "south", 1.37))))),
                new ArrayList<>(),
                2.8,
                35104.1);
    }
}
