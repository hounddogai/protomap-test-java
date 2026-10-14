package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PlanVersionItemEngines {
    private PlanVersionItemEngines() {}

    public static PlanVersionItemEngine defaultPlanVersionItemEngine(Registry flags) {
        return new PlanVersionItemEngine(
                new ArrayList<>(List.of(
                        new PlanVersionItemBookingDateOffsetAdjuster(1.15),
                        new FlaggedPlanVersionItemAdjuster(flags, "plan-version-item-pending", -4.0),
                        new TieredPlanVersionItemAdjuster(
                                new ArrayList<>(List.of(4809.0, 6150.0, 8317.0, 9328.0)),
                                new ArrayList<>(List.of(0.83, 1.06, 1.09, 1.13))),
                        new MinimumPlanVersionItemAdjuster(36.9),
                        new NamePlanVersionItemAdjuster(new HashMap<>(Map.of("west", 1.1, "south", 1.37, "retail", 1.19))),
                        new RoundingPlanVersionItemAdjuster(0.1))),
                new ArrayList<>(),
                5.0,
                14044.0);
    }
}
