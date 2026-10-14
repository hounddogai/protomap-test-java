package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AllocationRuleWorkflows {
    private AllocationRuleWorkflows() {}

    public static AllocationRuleCoordinator newAllocationRuleCoordinator(AllocationRuleStore store, Clock clock, Registry flags) {
        return new AllocationRuleCoordinator(
                store,
                AllocationRuleRules.defaultAllocationRuleValidator(),
                clock,
                new ArrayList<>(),
                AllocationRuleEngines.defaultAllocationRuleEngine(flags));
    }
}
