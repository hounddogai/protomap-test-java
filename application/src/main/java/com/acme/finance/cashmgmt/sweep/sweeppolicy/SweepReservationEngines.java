package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SweepReservationEngines {
    private SweepReservationEngines() {}

    public static SweepReservationEngine defaultSweepReservationEngine() {
        return new SweepReservationEngine(
                new ArrayList<>(List.of(
                        new MinimumSweepReservationAdjuster(12.8),
                        new LabelSweepReservationAdjuster(new HashMap<>(Map.of("west", 1.34, "central", 1.01))),
                        new RoundingSweepReservationAdjuster(1.0),
                        new TieredSweepReservationAdjuster(
                                new ArrayList<>(List.of(552.0, 1640.0, 7686.0)),
                                new ArrayList<>(List.of(0.98, 0.95, 0.83))),
                        new CapSweepReservationAdjuster(8087.0))),
                new ArrayList<>(),
                3.2,
                11227.4);
    }
}
