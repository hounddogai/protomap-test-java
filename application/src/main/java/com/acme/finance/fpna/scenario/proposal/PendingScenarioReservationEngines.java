package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingScenarioReservationEngines {
    private PendingScenarioReservationEngines() {}

    public static PendingScenarioReservationEngine defaultPendingScenarioReservationEngine(Registry flags) {
        return new PendingScenarioReservationEngine(
                new ArrayList<>(List.of(
                        new PendingScenarioReservationQuantityOffsetAdjuster(1.26),
                        new TieredPendingScenarioReservationAdjuster(
                                new ArrayList<>(List.of(2034.0, 5509.0)),
                                new ArrayList<>(List.of(1.1, 1.0))),
                        new RoundingPendingScenarioReservationAdjuster(0.05),
                        new LabelPendingScenarioReservationAdjuster(new HashMap<>(Map.of("retail", 1.23))),
                        new FlaggedPendingScenarioReservationAdjuster(flags, "pending-scenario-reservation-lenient", 8.7))),
                new ArrayList<>(),
                0.9,
                60801.2);
    }
}
