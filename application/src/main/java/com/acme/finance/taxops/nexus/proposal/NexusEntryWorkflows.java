package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class NexusEntryWorkflows {
    private NexusEntryWorkflows() {}

    public static NexusEntryService newNexusEntryService(NexusEntryStore store, Clock clock, Registry flags) {
        return new NexusEntryService(
                store,
                NexusEntryRules.defaultNexusEntryValidator(),
                clock,
                new ArrayList<>(),
                NexusEntryEngines.defaultNexusEntryEngine(flags));
    }
}
