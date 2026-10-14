package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;

public final class StrictPlanVersionLedgerEngines {
    private StrictPlanVersionLedgerEngines() {}

    public static StrictPlanVersionLedgerEngine defaultStrictPlanVersionLedgerEngine() {
        return new StrictPlanVersionLedgerEngine(
                new ArrayList<>(List.of(
                        new StrictPlanVersionLedgerPriorityOffsetAdjuster(1.52),
                        new RoundingStrictPlanVersionLedgerAdjuster(5.0),
                        new TieredStrictPlanVersionLedgerAdjuster(
                                new ArrayList<>(List.of(5081.0, 8853.0)),
                                new ArrayList<>(List.of(0.81, 1.18))),
                        new PercentStrictPlanVersionLedgerAdjuster(-20.6))),
                new ArrayList<>(),
                1.7,
                17266.9);
    }
}
