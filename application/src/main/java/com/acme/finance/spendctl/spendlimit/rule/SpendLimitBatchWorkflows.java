package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitBatchWorkflows {
    private SpendLimitBatchWorkflows() {}

    public static SpendLimitBatchWorkflow newSpendLimitBatchWorkflow(SpendLimitBatchStore store, Clock clock) {
        return new SpendLimitBatchWorkflow(
                store,
                SpendLimitBatchRules.defaultSpendLimitBatchValidator(),
                clock,
                new ArrayList<>());
    }
}
