package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationGroupEngines {
    private ReconciliationGroupEngines() {}

    public static ReconciliationGroupEngine defaultReconciliationGroupEngine() {
        return new ReconciliationGroupEngine(
                new ArrayList<>(List.of(
                        new RoundingReconciliationGroupAdjuster(5.0),
                        new MinimumReconciliationGroupAdjuster(49.8),
                        new CapReconciliationGroupAdjuster(12294.0))),
                new ArrayList<>(),
                4.2,
                9008.5);
    }
}
