package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationForecastEngines {
    private ReconciliationForecastEngines() {}

    public static ReconciliationForecastEngine defaultReconciliationForecastEngine() {
        return new ReconciliationForecastEngine(
                new ArrayList<>(List.of(
                        new RoundingReconciliationForecastAdjuster(5.0),
                        new CapReconciliationForecastAdjuster(41894.0),
                        new TieredReconciliationForecastAdjuster(
                                new ArrayList<>(List.of(1341.0, 7237.0, 7877.0, 9720.0)),
                                new ArrayList<>(List.of(1.16, 1.01, 1.13, 0.93))),
                        new SourceReconciliationForecastAdjuster(new HashMap<>(Map.of("west", 0.93, "south", 0.93))),
                        new PercentReconciliationForecastAdjuster(22.2))),
                new ArrayList<>(),
                0.7,
                69021.9);
    }
}
