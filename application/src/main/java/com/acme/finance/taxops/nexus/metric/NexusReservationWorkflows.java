package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class NexusReservationWorkflows {
    private NexusReservationWorkflows() {}

    public static NexusReservationWorkflow newNexusReservationWorkflow(NexusReservationStore store, Clock clock, Registry flags) {
        return new NexusReservationWorkflow(
                store,
                NexusReservationRules.defaultNexusReservationValidator(),
                clock,
                new ArrayList<>(),
                NexusReservationEngines.defaultNexusReservationEngine(flags));
    }
}
