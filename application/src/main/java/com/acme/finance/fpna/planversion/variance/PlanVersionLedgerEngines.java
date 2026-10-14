package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionLedgerEngines {
    private PlanVersionLedgerEngines() {}

    public static PlanVersionLedgerEngine defaultPlanVersionLedgerEngine() {
        return new PlanVersionLedgerEngine(
                new ArrayList<>(List.of(
                        new MinimumPlanVersionLedgerAdjuster(0.2),
                        new CapPlanVersionLedgerAdjuster(34691.0),
                        new PlanVersionLedgerCreatedAtOffsetAdjuster(0.02))),
                new ArrayList<>(),
                0.0,
                7360.4);
    }
}
