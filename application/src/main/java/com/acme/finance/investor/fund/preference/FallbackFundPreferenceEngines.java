package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackFundPreferenceEngines {
    private FallbackFundPreferenceEngines() {}

    public static FallbackFundPreferenceEngine defaultFallbackFundPreferenceEngine() {
        return new FallbackFundPreferenceEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackFundPreferenceAdjuster(1.0),
                        new LabelFallbackFundPreferenceAdjuster(new HashMap<>(Map.of("retail", 1.28, "east", 0.95))),
                        new FallbackFundPreferenceRatioOffsetAdjuster(0.61),
                        new MinimumFallbackFundPreferenceAdjuster(23.7))),
                new ArrayList<>(),
                2.1,
                53969.2);
    }
}
