package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingProvisionCycleWorkflows {
    private PendingProvisionCycleWorkflows() {}

    public static PendingProvisionCycleDesk newPendingProvisionCycleDesk(PendingProvisionCycleStore store, Clock clock) {
        return new PendingProvisionCycleDesk(
                store,
                PendingProvisionCycleRules.defaultPendingProvisionCycleValidator(),
                clock,
                new ArrayList<>(),
                PendingProvisionCycleEngines.defaultPendingProvisionCycleEngine());
    }
}
