package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalReconciliationCycleEngines {
    private GlobalReconciliationCycleEngines() {}

    public static GlobalReconciliationCycleEngine defaultGlobalReconciliationCycleEngine() {
        return new GlobalReconciliationCycleEngine(
                new ArrayList<>(List.of(
                        new PercentGlobalReconciliationCycleAdjuster(19.6),
                        new RoundingGlobalReconciliationCycleAdjuster(0.25),
                        new NameGlobalReconciliationCycleAdjuster(new HashMap<>(Map.of("north", 1.14))))),
                new ArrayList<>(),
                4.0,
                89069.2);
    }
}
