package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryAllocationAdjustmentWorkflows {
    private PrimaryAllocationAdjustmentWorkflows() {}

    public static PrimaryAllocationAdjustmentService newPrimaryAllocationAdjustmentService(PrimaryAllocationAdjustmentStore store, Clock clock) {
        return new PrimaryAllocationAdjustmentService(
                store,
                PrimaryAllocationAdjustmentRules.defaultPrimaryAllocationAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
