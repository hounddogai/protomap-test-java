package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedNexusProfileWorkflows {
    private BatchedNexusProfileWorkflows() {}

    public static BatchedNexusProfileService newBatchedNexusProfileService(BatchedNexusProfileStore store, Clock clock, Registry flags) {
        return new BatchedNexusProfileService(
                store,
                BatchedNexusProfileRules.defaultBatchedNexusProfileValidator(),
                clock,
                new ArrayList<>(),
                BatchedNexusProfileEngines.defaultBatchedNexusProfileEngine(flags));
    }
}
