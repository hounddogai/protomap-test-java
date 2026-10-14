package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalCapitalCallReservationWorkflows {
    private GlobalCapitalCallReservationWorkflows() {}

    public static GlobalCapitalCallReservationService newGlobalCapitalCallReservationService(GlobalCapitalCallReservationStore store, Clock clock) {
        return new GlobalCapitalCallReservationService(
                store,
                GlobalCapitalCallReservationRules.defaultGlobalCapitalCallReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
