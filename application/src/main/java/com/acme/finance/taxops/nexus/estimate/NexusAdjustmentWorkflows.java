package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NexusAdjustmentWorkflows {
    private NexusAdjustmentWorkflows() {}

    public static NexusAdjustmentService newNexusAdjustmentService(NexusAdjustmentStore store, Clock clock) {
        return new NexusAdjustmentService(
                store,
                NexusAdjustmentRules.defaultNexusAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
