package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RightOfUsePlanWorkflows {
    private RightOfUsePlanWorkflows() {}

    public static RightOfUsePlanDesk newRightOfUsePlanDesk(RightOfUsePlanStore store, Clock clock, Registry flags) {
        return new RightOfUsePlanDesk(
                store,
                RightOfUsePlanRules.defaultRightOfUsePlanValidator(),
                clock,
                new ArrayList<>(),
                RightOfUsePlanEngines.defaultRightOfUsePlanEngine(flags));
    }
}
