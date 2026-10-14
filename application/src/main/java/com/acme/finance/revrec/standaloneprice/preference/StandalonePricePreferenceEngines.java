package com.acme.finance.revrec.standaloneprice.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePricePreferenceEngines {
    private StandalonePricePreferenceEngines() {}

    public static StandalonePricePreferenceEngine defaultStandalonePricePreferenceEngine() {
        return new StandalonePricePreferenceEngine(
                new ArrayList<>(List.of(
                        new PercentStandalonePricePreferenceAdjuster(-14.0),
                        new CapStandalonePricePreferenceAdjuster(40312.0),
                        new RoundingStandalonePricePreferenceAdjuster(0.05),
                        new SegmentStandalonePricePreferenceAdjuster(new HashMap<>(Map.of("retail", 0.92, "east", 0.86))),
                        new TieredStandalonePricePreferenceAdjuster(
                                new ArrayList<>(List.of(6812.0, 8334.0)),
                                new ArrayList<>(List.of(0.84, 0.87))))),
                new ArrayList<>(),
                1.5,
                66817.7);
    }
}
