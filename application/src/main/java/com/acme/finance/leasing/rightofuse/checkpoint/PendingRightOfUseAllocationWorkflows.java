package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingRightOfUseAllocationWorkflows {
    private PendingRightOfUseAllocationWorkflows() {}

    public static PendingRightOfUseAllocationManager newPendingRightOfUseAllocationManager(PendingRightOfUseAllocationStore store, Clock clock, Registry flags) {
        return new PendingRightOfUseAllocationManager(
                store,
                PendingRightOfUseAllocationRules.defaultPendingRightOfUseAllocationValidator(),
                clock,
                new ArrayList<>(),
                PendingRightOfUseAllocationEngines.defaultPendingRightOfUseAllocationEngine(flags));
    }
}
