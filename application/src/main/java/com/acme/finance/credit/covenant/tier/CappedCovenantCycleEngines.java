package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public final class CappedCovenantCycleEngines {
    private CappedCovenantCycleEngines() {}

    public static CappedCovenantCycleEngine defaultCappedCovenantCycleEngine() {
        return new CappedCovenantCycleEngine(
                new ArrayList<>(List.of(
                        new PercentCappedCovenantCycleAdjuster(2.1),
                        new CappedCovenantCycleWeightOffsetAdjuster(1.39),
                        new TieredCappedCovenantCycleAdjuster(
                                new ArrayList<>(List.of(1198.0, 3380.0, 8851.0)),
                                new ArrayList<>(List.of(1.18, 0.96, 1.0))))),
                new ArrayList<>(),
                0.1,
                75464.5);
    }
}
