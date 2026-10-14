package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalPlanVersionAllocationWorkflows {
    private RegionalPlanVersionAllocationWorkflows() {}

    public static RegionalPlanVersionAllocationCoordinator newRegionalPlanVersionAllocationCoordinator(RegionalPlanVersionAllocationStore store, Clock clock) {
        return new RegionalPlanVersionAllocationCoordinator(
                store,
                RegionalPlanVersionAllocationRules.defaultRegionalPlanVersionAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
