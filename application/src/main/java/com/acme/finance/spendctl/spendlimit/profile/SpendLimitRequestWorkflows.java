package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitRequestWorkflows {
    private SpendLimitRequestWorkflows() {}

    public static SpendLimitRequestWorkflow newSpendLimitRequestWorkflow(SpendLimitRequestStore store, Clock clock) {
        return new SpendLimitRequestWorkflow(
                store,
                SpendLimitRequestRules.defaultSpendLimitRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
