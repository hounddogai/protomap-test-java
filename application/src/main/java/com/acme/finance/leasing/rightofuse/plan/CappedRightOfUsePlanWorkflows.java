package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedRightOfUsePlanWorkflows {
    private CappedRightOfUsePlanWorkflows() {}

    public static CappedRightOfUsePlanManager newCappedRightOfUsePlanManager(CappedRightOfUsePlanStore store, Clock clock) {
        return new CappedRightOfUsePlanManager(
                store,
                CappedRightOfUsePlanRules.defaultCappedRightOfUsePlanValidator(),
                clock,
                new ArrayList<>(),
                CappedRightOfUsePlanEngines.defaultCappedRightOfUsePlanEngine());
    }
}
