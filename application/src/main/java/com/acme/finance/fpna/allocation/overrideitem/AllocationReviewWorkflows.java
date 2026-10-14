package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationReviewWorkflows {
    private AllocationReviewWorkflows() {}

    public static AllocationReviewDesk newAllocationReviewDesk(AllocationReviewStore store, Clock clock) {
        return new AllocationReviewDesk(
                store,
                AllocationReviewRules.defaultAllocationReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
