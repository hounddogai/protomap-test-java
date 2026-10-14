package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveDriverWindowEngines {
    private AdaptiveDriverWindowEngines() {}

    public static AdaptiveDriverWindowEngine defaultAdaptiveDriverWindowEngine() {
        return new AdaptiveDriverWindowEngine(
                new ArrayList<>(List.of(
                        new AdaptiveDriverWindowCostOffsetAdjuster(0.65),
                        new TieredAdaptiveDriverWindowAdjuster(
                                new ArrayList<>(List.of(2149.0, 3397.0)),
                                new ArrayList<>(List.of(1.0, 1.09))),
                        new CapAdaptiveDriverWindowAdjuster(5119.0),
                        new LabelAdaptiveDriverWindowAdjuster(new HashMap<>(Map.of("west", 1.09))),
                        new RoundingAdaptiveDriverWindowAdjuster(5.0))),
                new ArrayList<>(),
                2.0,
                10574.7);
    }
}
