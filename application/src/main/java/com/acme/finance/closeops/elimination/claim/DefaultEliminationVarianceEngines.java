package com.acme.finance.closeops.elimination.claim;

import java.util.ArrayList;
import java.util.List;

public final class DefaultEliminationVarianceEngines {
    private DefaultEliminationVarianceEngines() {}

    public static DefaultEliminationVarianceEngine defaultDefaultEliminationVarianceEngine() {
        return new DefaultEliminationVarianceEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultEliminationVarianceAdjuster(-17.2),
                        new DefaultEliminationVarianceGraceDaysOffsetAdjuster(0.83),
                        new RoundingDefaultEliminationVarianceAdjuster(0.05),
                        new TieredDefaultEliminationVarianceAdjuster(
                                new ArrayList<>(List.of(862.0, 2331.0)),
                                new ArrayList<>(List.of(1.03, 0.88))))),
                new ArrayList<>(),
                3.3,
                40407.1);
    }
}
