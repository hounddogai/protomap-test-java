package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public final class CappedDriverVarianceEngines {
    private CappedDriverVarianceEngines() {}

    public static CappedDriverVarianceEngine defaultCappedDriverVarianceEngine() {
        return new CappedDriverVarianceEngine(
                new ArrayList<>(List.of(
                        new CapCappedDriverVarianceAdjuster(29676.0),
                        new PercentCappedDriverVarianceAdjuster(18.6),
                        new CappedDriverVarianceThresholdOffsetAdjuster(1.34),
                        new RoundingCappedDriverVarianceAdjuster(1.0),
                        new TieredCappedDriverVarianceAdjuster(
                                new ArrayList<>(List.of(2048.0, 2066.0, 4675.0, 7264.0)),
                                new ArrayList<>(List.of(0.96, 1.13, 1.08, 1.15))))),
                new ArrayList<>(),
                3.3,
                11505.9);
    }
}
