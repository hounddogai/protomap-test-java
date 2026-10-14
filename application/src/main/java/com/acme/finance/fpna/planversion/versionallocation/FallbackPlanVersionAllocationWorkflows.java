package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackPlanVersionAllocationWorkflows {
    private FallbackPlanVersionAllocationWorkflows() {}

    public static FallbackPlanVersionAllocationManager newFallbackPlanVersionAllocationManager(FallbackPlanVersionAllocationStore store, Clock clock, Registry flags) {
        return new FallbackPlanVersionAllocationManager(
                store,
                FallbackPlanVersionAllocationRules.defaultFallbackPlanVersionAllocationValidator(),
                clock,
                new ArrayList<>(),
                FallbackPlanVersionAllocationEngines.defaultFallbackPlanVersionAllocationEngine(flags));
    }
}
