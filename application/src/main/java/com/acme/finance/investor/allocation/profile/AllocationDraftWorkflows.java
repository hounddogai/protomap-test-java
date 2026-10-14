package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationDraftWorkflows {
    private AllocationDraftWorkflows() {}

    public static AllocationDraftDesk newAllocationDraftDesk(AllocationDraftStore store, Clock clock) {
        return new AllocationDraftDesk(
                store,
                AllocationDraftRules.defaultAllocationDraftValidator(),
                clock,
                new ArrayList<>(),
                AllocationDraftEngines.defaultAllocationDraftEngine());
    }
}
