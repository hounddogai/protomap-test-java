package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RightOfUseVarianceWorkflows {
    private RightOfUseVarianceWorkflows() {}

    public static RightOfUseVarianceWorkflow newRightOfUseVarianceWorkflow(RightOfUseVarianceStore store, Clock clock, Registry flags) {
        return new RightOfUseVarianceWorkflow(
                store,
                RightOfUseVarianceRules.defaultRightOfUseVarianceValidator(),
                clock,
                new ArrayList<>(),
                RightOfUseVarianceEngines.defaultRightOfUseVarianceEngine(flags));
    }
}
