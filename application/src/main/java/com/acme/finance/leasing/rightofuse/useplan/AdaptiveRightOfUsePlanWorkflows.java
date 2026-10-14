package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveRightOfUsePlanWorkflows {
    private AdaptiveRightOfUsePlanWorkflows() {}

    public static AdaptiveRightOfUsePlanService newAdaptiveRightOfUsePlanService(AdaptiveRightOfUsePlanStore store, Clock clock) {
        return new AdaptiveRightOfUsePlanService(
                store,
                AdaptiveRightOfUsePlanRules.defaultAdaptiveRightOfUsePlanValidator(),
                clock,
                new ArrayList<>());
    }
}
