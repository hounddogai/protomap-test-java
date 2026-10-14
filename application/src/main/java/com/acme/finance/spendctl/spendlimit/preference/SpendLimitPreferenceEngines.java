package com.acme.finance.spendctl.spendlimit.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitPreferenceEngines {
    private SpendLimitPreferenceEngines() {}

    public static SpendLimitPreferenceEngine defaultSpendLimitPreferenceEngine() {
        return new SpendLimitPreferenceEngine(
                new ArrayList<>(List.of(
                        new SpendLimitPreferenceFloorValueOffsetAdjuster(0.88),
                        new PercentSpendLimitPreferenceAdjuster(6.9),
                        new RoundingSpendLimitPreferenceAdjuster(5.0),
                        new CategorySpendLimitPreferenceAdjuster(
                                new HashMap<>(Map.of("central", 1.23, "online", 1.09, "south", 1.29))),
                        new MinimumSpendLimitPreferenceAdjuster(47.9),
                        new CapSpendLimitPreferenceAdjuster(3578.0))),
                new ArrayList<>(),
                4.6,
                6702.5);
    }
}
