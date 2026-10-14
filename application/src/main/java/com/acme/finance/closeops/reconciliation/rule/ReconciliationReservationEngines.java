package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationReservationEngines {
    private ReconciliationReservationEngines() {}

    public static ReconciliationReservationEngine defaultReconciliationReservationEngine(Registry flags) {
        return new ReconciliationReservationEngine(
                new ArrayList<>(List.of(
                        new MinimumReconciliationReservationAdjuster(20.8),
                        new CapReconciliationReservationAdjuster(30380.0),
                        new TieredReconciliationReservationAdjuster(
                                new ArrayList<>(List.of(1522.0, 5393.0, 7202.0)),
                                new ArrayList<>(List.of(0.93, 1.17, 1.19))),
                        new ReconciliationReservationWeightOffsetAdjuster(0.56),
                        new CountryReconciliationReservationAdjuster(new HashMap<>(Map.of("retail", 0.9))),
                        new FlaggedReconciliationReservationAdjuster(flags, "reconciliation-reservation-seasonal", 7.3))),
                new ArrayList<>(),
                1.5,
                71288.0);
    }
}
