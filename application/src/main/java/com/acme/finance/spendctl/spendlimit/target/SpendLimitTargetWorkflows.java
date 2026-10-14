package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitTargetWorkflows {
    private SpendLimitTargetWorkflows() {}

    public static SpendLimitTargetWorkflow newSpendLimitTargetWorkflow(SpendLimitTargetStore store, Clock clock) {
        return new SpendLimitTargetWorkflow(
                store,
                SpendLimitTargetRules.defaultSpendLimitTargetValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitTargetEngines.defaultSpendLimitTargetEngine());
    }
}
