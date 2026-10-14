package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public final class CappedPlanVersionProfileEngines {
    private CappedPlanVersionProfileEngines() {}

    public static CappedPlanVersionProfileEngine defaultCappedPlanVersionProfileEngine() {
        return new CappedPlanVersionProfileEngine(
                new ArrayList<>(List.of(
                        new PercentCappedPlanVersionProfileAdjuster(15.3),
                        new CapCappedPlanVersionProfileAdjuster(33042.0),
                        new TieredCappedPlanVersionProfileAdjuster(
                                new ArrayList<>(List.of(4884.0, 7107.0, 7208.0, 9185.0)),
                                new ArrayList<>(List.of(0.91, 0.9, 0.9, 1.01))))),
                new ArrayList<>(),
                1.9,
                32034.4);
    }
}
