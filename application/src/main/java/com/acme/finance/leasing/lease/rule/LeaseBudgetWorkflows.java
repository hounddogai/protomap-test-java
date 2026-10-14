package com.acme.finance.leasing.lease.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LeaseBudgetWorkflows {
    private LeaseBudgetWorkflows() {}

    public static LeaseBudgetWorkflow newLeaseBudgetWorkflow(LeaseBudgetStore store, Clock clock) {
        return new LeaseBudgetWorkflow(store, LeaseBudgetRules.defaultLeaseBudgetValidator(), clock, new ArrayList<>());
    }
}
