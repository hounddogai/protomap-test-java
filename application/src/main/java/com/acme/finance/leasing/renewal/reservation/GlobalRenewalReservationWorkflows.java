package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalRenewalReservationWorkflows {
    private GlobalRenewalReservationWorkflows() {}

    public static GlobalRenewalReservationCoordinator newGlobalRenewalReservationCoordinator(GlobalRenewalReservationStore store, Clock clock) {
        return new GlobalRenewalReservationCoordinator(
                store,
                GlobalRenewalReservationRules.defaultGlobalRenewalReservationValidator(),
                clock,
                new ArrayList<>(),
                GlobalRenewalReservationEngines.defaultGlobalRenewalReservationEngine());
    }
}
