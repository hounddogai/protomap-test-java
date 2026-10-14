package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PerformanceObligationReservationWorkflows {
    private PerformanceObligationReservationWorkflows() {}

    public static PerformanceObligationReservationWorkflow newPerformanceObligationReservationWorkflow(PerformanceObligationReservationStore store, Clock clock, Registry flags) {
        return new PerformanceObligationReservationWorkflow(
                store,
                PerformanceObligationReservationRules.defaultPerformanceObligationReservationValidator(),
                clock,
                new ArrayList<>(),
                PerformanceObligationReservationEngines.defaultPerformanceObligationReservationEngine(flags));
    }
}
