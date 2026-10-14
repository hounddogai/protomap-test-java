package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictCashPositionReservationEngines {
    private StrictCashPositionReservationEngines() {}

    public static StrictCashPositionReservationEngine defaultStrictCashPositionReservationEngine() {
        return new StrictCashPositionReservationEngine(
                new ArrayList<>(List.of(
                        new CapStrictCashPositionReservationAdjuster(3546.0),
                        new RoundingStrictCashPositionReservationAdjuster(0.1),
                        new LabelStrictCashPositionReservationAdjuster(new HashMap<>(Map.of("online", 1.21))),
                        new TieredStrictCashPositionReservationAdjuster(
                                new ArrayList<>(List.of(905.0, 6094.0)),
                                new ArrayList<>(List.of(0.87, 0.85))),
                        new MinimumStrictCashPositionReservationAdjuster(2.8))),
                new ArrayList<>(),
                4.4,
                47427.8);
    }
}
