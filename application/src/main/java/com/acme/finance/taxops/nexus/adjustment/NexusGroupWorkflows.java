package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NexusGroupWorkflows {
    private NexusGroupWorkflows() {}

    public static NexusGroupDesk newNexusGroupDesk(NexusGroupStore store, Clock clock) {
        return new NexusGroupDesk(store, NexusGroupRules.defaultNexusGroupValidator(), clock, new ArrayList<>());
    }
}
