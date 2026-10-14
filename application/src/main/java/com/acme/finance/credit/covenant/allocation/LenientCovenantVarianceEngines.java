package com.acme.finance.credit.covenant.allocation;

import java.util.ArrayList;
import java.util.List;

public final class LenientCovenantVarianceEngines {
    private LenientCovenantVarianceEngines() {}

    public static LenientCovenantVarianceEngine defaultLenientCovenantVarianceEngine() {
        return new LenientCovenantVarianceEngine(
                new ArrayList<>(List.of(
                        new PercentLenientCovenantVarianceAdjuster(24.7),
                        new RoundingLenientCovenantVarianceAdjuster(0.5),
                        new MinimumLenientCovenantVarianceAdjuster(43.7))),
                new ArrayList<>(),
                1.1,
                60146.4);
    }
}
