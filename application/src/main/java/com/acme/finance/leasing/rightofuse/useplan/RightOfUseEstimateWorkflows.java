package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseEstimateWorkflows {
    private RightOfUseEstimateWorkflows() {}

    public static RightOfUseEstimateService newRightOfUseEstimateService(RightOfUseEstimateStore store, Clock clock) {
        return new RightOfUseEstimateService(
                store,
                RightOfUseEstimateRules.defaultRightOfUseEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}
