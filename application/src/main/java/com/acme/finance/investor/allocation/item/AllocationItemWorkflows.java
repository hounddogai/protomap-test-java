package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AllocationItemWorkflows {
    private AllocationItemWorkflows() {}

    public static AllocationItemService newAllocationItemService(AllocationItemStore store, Clock clock) {
        return new AllocationItemService(
                store,
                AllocationItemRules.defaultAllocationItemValidator(),
                clock,
                new ArrayList<>(),
                AllocationItemEngines.defaultAllocationItemEngine());
    }
}
