package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedSpendLimitTargetWorkflows {
    private BatchedSpendLimitTargetWorkflows() {}

    public static BatchedSpendLimitTargetDesk newBatchedSpendLimitTargetDesk(BatchedSpendLimitTargetStore store, Clock clock, Registry flags) {
        return new BatchedSpendLimitTargetDesk(
                store,
                BatchedSpendLimitTargetRules.defaultBatchedSpendLimitTargetValidator(),
                clock,
                new ArrayList<>(),
                BatchedSpendLimitTargetEngines.defaultBatchedSpendLimitTargetEngine(flags));
    }
}
