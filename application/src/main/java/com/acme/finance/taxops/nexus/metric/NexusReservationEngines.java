package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NexusReservationEngines {
    private NexusReservationEngines() {}

    public static NexusReservationEngine defaultNexusReservationEngine(Registry flags) {
        return new NexusReservationEngine(
                new ArrayList<>(List.of(
                        new UnitNexusReservationAdjuster(new HashMap<>(Map.of("south", 1.03, "retail", 1.24, "east", 1.09))),
                        new TieredNexusReservationAdjuster(
                                new ArrayList<>(List.of(2140.0, 3573.0, 4966.0, 7439.0)),
                                new ArrayList<>(List.of(0.86, 1.13, 1.04, 0.91))),
                        new NexusReservationCostOffsetAdjuster(0.45),
                        new FlaggedNexusReservationAdjuster(flags, "nexus-reservation-seasonal", -3.9),
                        new CapNexusReservationAdjuster(30436.0))),
                new ArrayList<>(),
                2.3,
                78144.4);
    }
}
