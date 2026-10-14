package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseRequestWorkflows {
    private RightOfUseRequestWorkflows() {}

    public static RightOfUseRequestCoordinator newRightOfUseRequestCoordinator(RightOfUseRequestStore store, Clock clock) {
        return new RightOfUseRequestCoordinator(
                store,
                RightOfUseRequestRules.defaultRightOfUseRequestValidator(),
                clock,
                new ArrayList<>(),
                RightOfUseRequestEngines.defaultRightOfUseRequestEngine());
    }
}
