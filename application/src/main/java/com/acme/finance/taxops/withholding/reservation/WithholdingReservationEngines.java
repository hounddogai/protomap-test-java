package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WithholdingReservationEngines {
    private WithholdingReservationEngines() {}

    public static WithholdingReservationEngine defaultWithholdingReservationEngine() {
        return new WithholdingReservationEngine(
                new ArrayList<>(List.of(
                        new TieredWithholdingReservationAdjuster(
                                new ArrayList<>(List.of(263.0, 5261.0, 9933.0)),
                                new ArrayList<>(List.of(0.96, 0.81, 0.96))),
                        new NameWithholdingReservationAdjuster(
                                new HashMap<>(Map.of("retail", 0.83, "online", 1.13, "central", 1.13))),
                        new CapWithholdingReservationAdjuster(31264.0))),
                new ArrayList<>(),
                0.5,
                90018.6);
    }
}
