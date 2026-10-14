package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CapitalCallAllocationWorkflows {
    private CapitalCallAllocationWorkflows() {}

    public static CapitalCallAllocationDesk newCapitalCallAllocationDesk(CapitalCallAllocationStore store, Clock clock) {
        return new CapitalCallAllocationDesk(
                store,
                CapitalCallAllocationRules.defaultCapitalCallAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
