package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackExposureBudgetEngines {
    private FallbackExposureBudgetEngines() {}

    public static FallbackExposureBudgetEngine defaultFallbackExposureBudgetEngine(Registry flags) {
        return new FallbackExposureBudgetEngine(
                new ArrayList<>(List.of(
                        new FallbackExposureBudgetEndsAtOffsetAdjuster(0.21),
                        new CapFallbackExposureBudgetAdjuster(13296.0),
                        new FlaggedFallbackExposureBudgetAdjuster(flags, "fallback-exposure-budget-tiered", 5.7))),
                new ArrayList<>(),
                3.0,
                1375.1);
    }
}
