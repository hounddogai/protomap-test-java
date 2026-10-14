package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionReservationEngines {
    private PlanVersionReservationEngines() {}

    public static PlanVersionReservationEngine defaultPlanVersionReservationEngine(Registry flags) {
        return new PlanVersionReservationEngine(
                new ArrayList<>(List.of(
                        new CapPlanVersionReservationAdjuster(43907.0),
                        new FlaggedPlanVersionReservationAdjuster(flags, "plan-version-reservation-tiered", -5.9),
                        new MinimumPlanVersionReservationAdjuster(7.3),
                        new TieredPlanVersionReservationAdjuster(
                                new ArrayList<>(List.of(1115.0, 7152.0)),
                                new ArrayList<>(List.of(1.04, 0.91))))),
                new ArrayList<>(),
                4.0,
                25443.9);
    }
}
