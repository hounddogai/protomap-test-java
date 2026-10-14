package com.acme.finance.closeops.reconciliation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveReconciliationReservationEngines {
    private AdaptiveReconciliationReservationEngines() {}

    public static AdaptiveReconciliationReservationEngine defaultAdaptiveReconciliationReservationEngine() {
        return new AdaptiveReconciliationReservationEngine(
                new ArrayList<>(List.of(
                        new AdaptiveReconciliationReservationWeightOffsetAdjuster(1.46),
                        new PercentAdaptiveReconciliationReservationAdjuster(-24.7),
                        new MinimumAdaptiveReconciliationReservationAdjuster(33.2))),
                new ArrayList<>(),
                4.8,
                18732.9);
    }
}
