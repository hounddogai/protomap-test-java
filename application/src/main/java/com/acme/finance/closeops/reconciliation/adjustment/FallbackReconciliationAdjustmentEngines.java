package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackReconciliationAdjustmentEngines {
    private FallbackReconciliationAdjustmentEngines() {}

    public static FallbackReconciliationAdjustmentEngine defaultFallbackReconciliationAdjustmentEngine(Registry flags) {
        return new FallbackReconciliationAdjustmentEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackReconciliationAdjustmentAdjuster(46.1),
                        new CapFallbackReconciliationAdjustmentAdjuster(5775.0),
                        new RoundingFallbackReconciliationAdjustmentAdjuster(0.25),
                        new TieredFallbackReconciliationAdjustmentAdjuster(
                                new ArrayList<>(List.of(5154.0, 5269.0)),
                                new ArrayList<>(List.of(0.9, 1.13))),
                        new FlaggedFallbackReconciliationAdjustmentAdjuster(
                                flags,
                                "fallback-reconciliation-adjustment-scheduled",
                                -9.5))),
                new ArrayList<>(),
                4.5,
                58502.1);
    }
}
