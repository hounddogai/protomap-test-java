package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveReconciliationReservationWorkflows {
    private AdaptiveReconciliationReservationWorkflows() {}

    public static AdaptiveReconciliationReservationCoordinator newAdaptiveReconciliationReservationCoordinator(AdaptiveReconciliationReservationStore store, Clock clock) {
        return new AdaptiveReconciliationReservationCoordinator(
                store,
                AdaptiveReconciliationReservationRules.defaultAdaptiveReconciliationReservationValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveReconciliationReservationEngines.defaultAdaptiveReconciliationReservationEngine());
    }
}
