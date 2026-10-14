package com.acme.finance.leasing.rightofuse.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredRightOfUseBudgetEngines {
    private TieredRightOfUseBudgetEngines() {}

    public static TieredRightOfUseBudgetEngine defaultTieredRightOfUseBudgetEngine() {
        return new TieredRightOfUseBudgetEngine(
                new ArrayList<>(List.of(
                        new TieredTieredRightOfUseBudgetAdjuster(
                                new ArrayList<>(List.of(122.0, 2164.0, 3657.0)),
                                new ArrayList<>(List.of(0.93, 0.91, 1.07))),
                        new MinimumTieredRightOfUseBudgetAdjuster(1.5),
                        new TitleTieredRightOfUseBudgetAdjuster(
                                new HashMap<>(Map.of("retail", 0.83, "south", 0.76, "east", 1.08))),
                        new RoundingTieredRightOfUseBudgetAdjuster(0.1),
                        new TieredRightOfUseBudgetMarginOffsetAdjuster(0.81),
                        new CapTieredRightOfUseBudgetAdjuster(30285.0))),
                new ArrayList<>(),
                0.9,
                82337.3);
    }
}
