package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ReconciliationVarianceEngines {
    private ReconciliationVarianceEngines() {}

    public static ReconciliationVarianceEngine defaultReconciliationVarianceEngine(Registry flags) {
        return new ReconciliationVarianceEngine(
                new ArrayList<>(List.of(
                        new FlaggedReconciliationVarianceAdjuster(flags, "reconciliation-variance-global", -4.5),
                        new MinimumReconciliationVarianceAdjuster(22.4),
                        new ReconciliationVarianceMaximumOffsetAdjuster(1.61),
                        new TieredReconciliationVarianceAdjuster(
                                new ArrayList<>(List.of(785.0, 3245.0, 5569.0)),
                                new ArrayList<>(List.of(1.09, 0.87, 0.92))),
                        new PercentReconciliationVarianceAdjuster(2.8),
                        new RoundingReconciliationVarianceAdjuster(5.0))),
                new ArrayList<>(),
                2.0,
                60331.3);
    }
}
