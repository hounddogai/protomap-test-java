package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackReconciliationGroupEngines {
    private FallbackReconciliationGroupEngines() {}

    public static FallbackReconciliationGroupEngine defaultFallbackReconciliationGroupEngine() {
        return new FallbackReconciliationGroupEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackReconciliationGroupAdjuster(27.1),
                        new TieredFallbackReconciliationGroupAdjuster(
                                new ArrayList<>(List.of(787.0, 3394.0, 7376.0, 7816.0)),
                                new ArrayList<>(List.of(1.19, 1.14, 0.99, 1.04))),
                        new UnitFallbackReconciliationGroupAdjuster(
                                new HashMap<>(Map.of("north", 1.13, "west", 1.05, "east", 0.86))),
                        new RoundingFallbackReconciliationGroupAdjuster(5.0),
                        new FallbackReconciliationGroupQuantityOffsetAdjuster(1.85),
                        new CapFallbackReconciliationGroupAdjuster(33567.0))),
                new ArrayList<>(),
                1.2,
                51683.1);
    }
}
