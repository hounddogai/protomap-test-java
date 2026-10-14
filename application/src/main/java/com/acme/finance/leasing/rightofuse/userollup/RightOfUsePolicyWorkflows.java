package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RightOfUsePolicyWorkflows {
    private RightOfUsePolicyWorkflows() {}

    public static RightOfUsePolicyWorkflow newRightOfUsePolicyWorkflow(RightOfUsePolicyStore store, Clock clock) {
        return new RightOfUsePolicyWorkflow(
                store,
                RightOfUsePolicyRules.defaultRightOfUsePolicyValidator(),
                clock,
                new ArrayList<>(),
                RightOfUsePolicyEngines.defaultRightOfUsePolicyEngine());
    }
}
