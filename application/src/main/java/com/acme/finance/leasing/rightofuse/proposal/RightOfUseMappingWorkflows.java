package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseMappingWorkflows {
    private RightOfUseMappingWorkflows() {}

    public static RightOfUseMappingDesk newRightOfUseMappingDesk(RightOfUseMappingStore store, Clock clock) {
        return new RightOfUseMappingDesk(
                store,
                RightOfUseMappingRules.defaultRightOfUseMappingValidator(),
                clock,
                new ArrayList<>(),
                RightOfUseMappingEngines.defaultRightOfUseMappingEngine());
    }
}
