package com.acme.finance.fpna.planversion.profile;

import java.util.ArrayList;
import java.util.List;

public final class StrictPlanVersionReservationEngines {
    private StrictPlanVersionReservationEngines() {}

    public static StrictPlanVersionReservationEngine defaultStrictPlanVersionReservationEngine() {
        return new StrictPlanVersionReservationEngine(
                new ArrayList<>(List.of(
                        new TieredStrictPlanVersionReservationAdjuster(
                                new ArrayList<>(List.of(4891.0, 5379.0, 5813.0)),
                                new ArrayList<>(List.of(1.17, 1.12, 0.91))),
                        new MinimumStrictPlanVersionReservationAdjuster(48.5),
                        new StrictPlanVersionReservationVersionOffsetAdjuster(0.62),
                        new RoundingStrictPlanVersionReservationAdjuster(0.1),
                        new CapStrictPlanVersionReservationAdjuster(33212.0))),
                new ArrayList<>(),
                3.1,
                37860.9);
    }
}
