package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public final class CappedPlanVersionItemEngines {
    private CappedPlanVersionItemEngines() {}

    public static CappedPlanVersionItemEngine defaultCappedPlanVersionItemEngine() {
        return new CappedPlanVersionItemEngine(
                new ArrayList<>(List.of(
                        new RoundingCappedPlanVersionItemAdjuster(0.25),
                        new MinimumCappedPlanVersionItemAdjuster(26.1),
                        new TieredCappedPlanVersionItemAdjuster(
                                new ArrayList<>(List.of(4229.0, 6359.0)),
                                new ArrayList<>(List.of(0.8, 0.87))))),
                new ArrayList<>(),
                2.2,
                44360.8);
    }
}
