package com.acme.finance.taxops.provision.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ProvisionReservationWorkflows {
    private ProvisionReservationWorkflows() {}

    public static ProvisionReservationManager newProvisionReservationManager(ProvisionReservationStore store, Clock clock, Registry flags) {
        return new ProvisionReservationManager(
                store,
                ProvisionReservationRules.defaultProvisionReservationValidator(),
                clock,
                new ArrayList<>(),
                ProvisionReservationEngines.defaultProvisionReservationEngine(flags));
    }
}
