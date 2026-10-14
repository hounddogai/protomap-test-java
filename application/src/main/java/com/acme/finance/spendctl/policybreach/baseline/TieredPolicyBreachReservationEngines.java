package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredPolicyBreachReservationEngines {
    private TieredPolicyBreachReservationEngines() {}

    public static TieredPolicyBreachReservationEngine defaultTieredPolicyBreachReservationEngine(Registry flags) {
        return new TieredPolicyBreachReservationEngine(
                new ArrayList<>(List.of(
                        new LabelTieredPolicyBreachReservationAdjuster(
                                new HashMap<>(Map.of("online", 1.24, "central", 1.04, "north", 1.22))),
                        new RoundingTieredPolicyBreachReservationAdjuster(0.1),
                        new FlaggedTieredPolicyBreachReservationAdjuster(
                                flags,
                                "tiered-policy-breach-reservation-scheduled",
                                3.6),
                        new TieredPolicyBreachReservationUpdatedAtOffsetAdjuster(0.94),
                        new MinimumTieredPolicyBreachReservationAdjuster(20.6))),
                new ArrayList<>(),
                2.3,
                68226.3);
    }
}
