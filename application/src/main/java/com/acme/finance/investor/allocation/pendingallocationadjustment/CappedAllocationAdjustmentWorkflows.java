package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedAllocationAdjustmentWorkflows {
    private CappedAllocationAdjustmentWorkflows() {}

    public static CappedAllocationAdjustmentService newCappedAllocationAdjustmentService(CappedAllocationAdjustmentStore store, Clock clock, Registry flags) {
        return new CappedAllocationAdjustmentService(
                store,
                CappedAllocationAdjustmentRules.defaultCappedAllocationAdjustmentValidator(),
                clock,
                new ArrayList<>(),
                CappedAllocationAdjustmentEngines.defaultCappedAllocationAdjustmentEngine(flags));
    }
}
