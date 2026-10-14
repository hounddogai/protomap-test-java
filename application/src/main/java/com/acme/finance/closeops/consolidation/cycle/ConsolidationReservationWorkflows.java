package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ConsolidationReservationWorkflows {
    private ConsolidationReservationWorkflows() {}

    public static ConsolidationReservationManager newConsolidationReservationManager(ConsolidationReservationStore store, Clock clock) {
        return new ConsolidationReservationManager(
                store,
                ConsolidationReservationRules.defaultConsolidationReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
