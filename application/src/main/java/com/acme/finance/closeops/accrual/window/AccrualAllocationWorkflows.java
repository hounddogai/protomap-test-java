package com.acme.finance.closeops.accrual.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualAllocationWorkflows {
    private AccrualAllocationWorkflows() {}

    public static AccrualAllocationDesk newAccrualAllocationDesk(AccrualAllocationStore store, Clock clock) {
        return new AccrualAllocationDesk(
                store,
                AccrualAllocationRules.defaultAccrualAllocationValidator(),
                clock,
                new ArrayList<>(),
                AccrualAllocationEngines.defaultAccrualAllocationEngine());
    }
}
