package com.acme.finance.closeops.accrual.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualReservationWorkflows {
    private AccrualReservationWorkflows() {}

    public static AccrualReservationDesk newAccrualReservationDesk(AccrualReservationStore store, Clock clock) {
        return new AccrualReservationDesk(
                store,
                AccrualReservationRules.defaultAccrualReservationValidator(),
                clock,
                new ArrayList<>(),
                AccrualReservationEngines.defaultAccrualReservationEngine());
    }
}
