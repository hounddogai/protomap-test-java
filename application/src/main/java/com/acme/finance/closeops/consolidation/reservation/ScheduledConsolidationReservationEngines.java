package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledConsolidationReservationEngines {
    private ScheduledConsolidationReservationEngines() {}

    public static ScheduledConsolidationReservationEngine defaultScheduledConsolidationReservationEngine() {
        return new ScheduledConsolidationReservationEngine(
                new ArrayList<>(List.of(
                        new CapScheduledConsolidationReservationAdjuster(16349.0),
                        new LabelScheduledConsolidationReservationAdjuster(
                                new HashMap<>(Map.of("west", 1.37, "central", 1.18, "online", 1.1))),
                        new RoundingScheduledConsolidationReservationAdjuster(0.25),
                        new TieredScheduledConsolidationReservationAdjuster(
                                new ArrayList<>(List.of(153.0, 2071.0, 6185.0)),
                                new ArrayList<>(List.of(0.86, 0.95, 1.08))),
                        new PercentScheduledConsolidationReservationAdjuster(19.0))),
                new ArrayList<>(),
                2.5,
                66558.8);
    }
}
