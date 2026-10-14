package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingTaxReturnReservationEngines {
    private RollingTaxReturnReservationEngines() {}

    public static RollingTaxReturnReservationEngine defaultRollingTaxReturnReservationEngine() {
        return new RollingTaxReturnReservationEngine(
                new ArrayList<>(List.of(
                        new MinimumRollingTaxReturnReservationAdjuster(11.2),
                        new PercentRollingTaxReturnReservationAdjuster(-13.0),
                        new TieredRollingTaxReturnReservationAdjuster(
                                new ArrayList<>(List.of(8375.0, 9710.0)),
                                new ArrayList<>(List.of(0.85, 0.94))),
                        new ChannelRollingTaxReturnReservationAdjuster(
                                new HashMap<>(Map.of("central", 1.35, "west", 0.95, "retail", 0.87))),
                        new RoundingRollingTaxReturnReservationAdjuster(1.0))),
                new ArrayList<>(),
                3.9,
                92100.2);
    }
}
