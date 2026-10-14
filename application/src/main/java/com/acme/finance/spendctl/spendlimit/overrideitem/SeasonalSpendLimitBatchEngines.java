package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalSpendLimitBatchEngines {
    private SeasonalSpendLimitBatchEngines() {}

    public static SeasonalSpendLimitBatchEngine defaultSeasonalSpendLimitBatchEngine(Registry flags) {
        return new SeasonalSpendLimitBatchEngine(
                new ArrayList<>(List.of(
                        new PercentSeasonalSpendLimitBatchAdjuster(8.2),
                        new MinimumSeasonalSpendLimitBatchAdjuster(24.9),
                        new RoundingSeasonalSpendLimitBatchAdjuster(0.5),
                        new FlaggedSeasonalSpendLimitBatchAdjuster(flags, "seasonal-spend-limit-batch-fallback", -0.1),
                        new LocaleSeasonalSpendLimitBatchAdjuster(new HashMap<>(Map.of("retail", 0.86))),
                        new SeasonalSpendLimitBatchFloorValueOffsetAdjuster(0.65))),
                new ArrayList<>(),
                0.1,
                12158.9);
    }
}
