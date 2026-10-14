package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantBatchWorkflows {
    private CovenantBatchWorkflows() {}

    public static CovenantBatchService newCovenantBatchService(CovenantBatchStore store, Clock clock, Registry flags) {
        return new CovenantBatchService(
                store,
                CovenantBatchRules.defaultCovenantBatchValidator(),
                clock,
                new ArrayList<>(),
                CovenantBatchEngines.defaultCovenantBatchEngine(flags));
    }
}
