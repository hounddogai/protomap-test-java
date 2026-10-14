package com.acme.finance.fpna.allocation.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationLedgerWorkflows {
    private AllocationLedgerWorkflows() {}

    public static AllocationLedgerService newAllocationLedgerService(AllocationLedgerStore store, Clock clock) {
        return new AllocationLedgerService(
                store,
                AllocationLedgerRules.defaultAllocationLedgerValidator(),
                clock,
                new ArrayList<>(),
                AllocationLedgerEngines.defaultAllocationLedgerEngine());
    }
}
