package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryConsolidationReservationEngines {
    private PrimaryConsolidationReservationEngines() {}

    public static PrimaryConsolidationReservationEngine defaultPrimaryConsolidationReservationEngine() {
        return new PrimaryConsolidationReservationEngine(
                new ArrayList<>(List.of(
                        new TieredPrimaryConsolidationReservationAdjuster(
                                new ArrayList<>(List.of(263.0, 3709.0, 3781.0)),
                                new ArrayList<>(List.of(0.84, 1.0, 0.94))),
                        new MinimumPrimaryConsolidationReservationAdjuster(13.3),
                        new PercentPrimaryConsolidationReservationAdjuster(-20.1))),
                new ArrayList<>(),
                3.6,
                78607.3);
    }
}
