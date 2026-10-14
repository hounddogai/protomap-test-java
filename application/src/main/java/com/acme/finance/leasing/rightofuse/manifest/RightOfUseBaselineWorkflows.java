package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUseBaselineWorkflows {
    private RightOfUseBaselineWorkflows() {}

    public static RightOfUseBaselineManager newRightOfUseBaselineManager(RightOfUseBaselineStore store, Clock clock) {
        return new RightOfUseBaselineManager(
                store,
                RightOfUseBaselineRules.defaultRightOfUseBaselineValidator(),
                clock,
                new ArrayList<>());
    }
}
