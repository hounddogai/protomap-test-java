package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public final class FallbackRightOfUseBudgetEngines {
    private FallbackRightOfUseBudgetEngines() {}

    public static FallbackRightOfUseBudgetEngine defaultFallbackRightOfUseBudgetEngine() {
        return new FallbackRightOfUseBudgetEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackRightOfUseBudgetAdjuster(21.1),
                        new TieredFallbackRightOfUseBudgetAdjuster(
                                new ArrayList<>(List.of(632.0, 2872.0, 4859.0, 5018.0)),
                                new ArrayList<>(List.of(0.86, 1.09, 1.07, 0.85))),
                        new RoundingFallbackRightOfUseBudgetAdjuster(0.1),
                        new FallbackRightOfUseBudgetCeilingOffsetAdjuster(1.31),
                        new PercentFallbackRightOfUseBudgetAdjuster(-2.8))),
                new ArrayList<>(),
                0.6,
                62038.5);
    }
}
