package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalSpendLimitGroupWorkflows {
    private GlobalSpendLimitGroupWorkflows() {}

    public static GlobalSpendLimitGroupWorkflow newGlobalSpendLimitGroupWorkflow(GlobalSpendLimitGroupStore store, Clock clock) {
        return new GlobalSpendLimitGroupWorkflow(
                store,
                GlobalSpendLimitGroupRules.defaultGlobalSpendLimitGroupValidator(),
                clock,
                new ArrayList<>());
    }
}
