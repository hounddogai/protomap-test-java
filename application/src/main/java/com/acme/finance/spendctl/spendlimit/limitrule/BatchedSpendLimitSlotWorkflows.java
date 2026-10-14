package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedSpendLimitSlotWorkflows {
    private BatchedSpendLimitSlotWorkflows() {}

    public static BatchedSpendLimitSlotManager newBatchedSpendLimitSlotManager(BatchedSpendLimitSlotStore store, Clock clock, Registry flags) {
        return new BatchedSpendLimitSlotManager(
                store,
                BatchedSpendLimitSlotRules.defaultBatchedSpendLimitSlotValidator(),
                clock,
                new ArrayList<>(),
                BatchedSpendLimitSlotEngines.defaultBatchedSpendLimitSlotEngine(flags));
    }
}
