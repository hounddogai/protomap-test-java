package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalAllocationWindowWorkflows {
    private GlobalAllocationWindowWorkflows() {}

    public static GlobalAllocationWindowCoordinator newGlobalAllocationWindowCoordinator(GlobalAllocationWindowStore store, Clock clock) {
        return new GlobalAllocationWindowCoordinator(
                store,
                GlobalAllocationWindowRules.defaultGlobalAllocationWindowValidator(),
                clock,
                new ArrayList<>(),
                GlobalAllocationWindowEngines.defaultGlobalAllocationWindowEngine());
    }
}
