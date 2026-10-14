package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalDriverMilestoneWorkflows {
    private RegionalDriverMilestoneWorkflows() {}

    public static RegionalDriverMilestoneCoordinator newRegionalDriverMilestoneCoordinator(RegionalDriverMilestoneStore store, Clock clock) {
        return new RegionalDriverMilestoneCoordinator(
                store,
                RegionalDriverMilestoneRules.defaultRegionalDriverMilestoneValidator(),
                clock,
                new ArrayList<>());
    }
}
