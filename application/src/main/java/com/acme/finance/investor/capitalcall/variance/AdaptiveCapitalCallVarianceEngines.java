package com.acme.finance.investor.capitalcall.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCapitalCallVarianceEngines {
    private AdaptiveCapitalCallVarianceEngines() {}

    public static AdaptiveCapitalCallVarianceEngine defaultAdaptiveCapitalCallVarianceEngine(Registry flags) {
        return new AdaptiveCapitalCallVarianceEngine(
                new ArrayList<>(List.of(
                        new FlaggedAdaptiveCapitalCallVarianceAdjuster(flags, "adaptive-capital-call-variance-rolling", -1.9),
                        new PercentAdaptiveCapitalCallVarianceAdjuster(8.9),
                        new CapAdaptiveCapitalCallVarianceAdjuster(31876.0),
                        new AdaptiveCapitalCallVarianceQuantityOffsetAdjuster(1.53))),
                new ArrayList<>(),
                0.1,
                62561.0);
    }
}
