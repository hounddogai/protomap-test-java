package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SpendLimitForecastEngines {
    private SpendLimitForecastEngines() {}

    public static SpendLimitForecastEngine defaultSpendLimitForecastEngine(Registry flags) {
        return new SpendLimitForecastEngine(
                new ArrayList<>(List.of(
                        new MinimumSpendLimitForecastAdjuster(16.2),
                        new SpendLimitForecastBatchSizeOffsetAdjuster(1.02),
                        new CapSpendLimitForecastAdjuster(43894.0),
                        new CategorySpendLimitForecastAdjuster(new HashMap<>(Map.of("west", 0.86, "north", 1.19))),
                        new FlaggedSpendLimitForecastAdjuster(flags, "spend-limit-forecast-rolling", -6.6))),
                new ArrayList<>(),
                1.0,
                52367.8);
    }
}
