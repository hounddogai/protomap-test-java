package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PlanVersionAllocationEngines {
    private PlanVersionAllocationEngines() {}

    public static PlanVersionAllocationEngine defaultPlanVersionAllocationEngine(Registry flags) {
        return new PlanVersionAllocationEngine(
                new ArrayList<>(List.of(
                        new CapPlanVersionAllocationAdjuster(8333.0),
                        new FlaggedPlanVersionAllocationAdjuster(flags, "plan-version-allocation-tiered", -9.2),
                        new RoundingPlanVersionAllocationAdjuster(0.05))),
                new ArrayList<>(),
                2.6,
                91178.0);
    }
}
