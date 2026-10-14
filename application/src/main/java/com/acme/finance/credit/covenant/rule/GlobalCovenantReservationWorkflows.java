package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalCovenantReservationWorkflows {
    private GlobalCovenantReservationWorkflows() {}

    public static GlobalCovenantReservationService newGlobalCovenantReservationService(GlobalCovenantReservationStore store, Clock clock) {
        return new GlobalCovenantReservationService(
                store,
                GlobalCovenantReservationRules.defaultGlobalCovenantReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
