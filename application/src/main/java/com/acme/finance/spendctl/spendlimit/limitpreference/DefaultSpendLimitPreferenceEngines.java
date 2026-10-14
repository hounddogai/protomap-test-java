package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultSpendLimitPreferenceEngines {
    private DefaultSpendLimitPreferenceEngines() {}

    public static DefaultSpendLimitPreferenceEngine defaultDefaultSpendLimitPreferenceEngine() {
        return new DefaultSpendLimitPreferenceEngine(
                new ArrayList<>(List.of(
                        new CapDefaultSpendLimitPreferenceAdjuster(23822.0),
                        new TieredDefaultSpendLimitPreferenceAdjuster(
                                new ArrayList<>(List.of(2015.0, 7869.0)),
                                new ArrayList<>(List.of(0.95, 1.07))),
                        new MinimumDefaultSpendLimitPreferenceAdjuster(20.1),
                        new RoundingDefaultSpendLimitPreferenceAdjuster(1.0),
                        new DefaultSpendLimitPreferenceAttemptsOffsetAdjuster(0.74),
                        new TitleDefaultSpendLimitPreferenceAdjuster(new HashMap<>(Map.of("east", 0.75, "west", 0.99))))),
                new ArrayList<>(),
                3.9,
                3561.4);
    }
}
