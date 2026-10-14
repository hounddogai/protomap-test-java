package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalRightOfUseBudgetWorkflows {
    private RegionalRightOfUseBudgetWorkflows() {}

    public static RegionalRightOfUseBudgetWorkflow newRegionalRightOfUseBudgetWorkflow(RegionalRightOfUseBudgetStore store, Clock clock) {
        return new RegionalRightOfUseBudgetWorkflow(
                store,
                RegionalRightOfUseBudgetRules.defaultRegionalRightOfUseBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
