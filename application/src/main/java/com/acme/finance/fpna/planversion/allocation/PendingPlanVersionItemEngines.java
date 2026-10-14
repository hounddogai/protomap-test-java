package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingPlanVersionItemEngines {
    private PendingPlanVersionItemEngines() {}

    public static PendingPlanVersionItemEngine defaultPendingPlanVersionItemEngine(Registry flags) {
        return new PendingPlanVersionItemEngine(
                new ArrayList<>(List.of(
                        new TieredPendingPlanVersionItemAdjuster(
                                new ArrayList<>(List.of(3717.0, 9070.0)),
                                new ArrayList<>(List.of(0.86, 1.08))),
                        new CapPendingPlanVersionItemAdjuster(8893.0),
                        new FlaggedPendingPlanVersionItemAdjuster(flags, "pending-plan-version-item-regional", 4.3),
                        new PercentPendingPlanVersionItemAdjuster(-0.5))),
                new ArrayList<>(),
                0.7,
                90294.3);
    }
}
