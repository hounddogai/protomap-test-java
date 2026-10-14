package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationRollupEngines {
    private ReconciliationRollupEngines() {}

    public static ReconciliationRollupEngine defaultReconciliationRollupEngine() {
        return new ReconciliationRollupEngine(
                new ArrayList<>(List.of(
                        new TieredReconciliationRollupAdjuster(
                                new ArrayList<>(List.of(669.0, 3497.0, 5437.0)),
                                new ArrayList<>(List.of(1.12, 1.14, 0.97))),
                        new SourceReconciliationRollupAdjuster(new HashMap<>(Map.of("north", 1.18))),
                        new PercentReconciliationRollupAdjuster(7.5),
                        new ReconciliationRollupAttemptsOffsetAdjuster(1.64))),
                new ArrayList<>(),
                2.6,
                79369.3);
    }
}
