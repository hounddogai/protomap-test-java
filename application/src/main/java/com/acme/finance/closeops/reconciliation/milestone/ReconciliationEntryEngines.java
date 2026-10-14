package com.acme.finance.closeops.reconciliation.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationEntryEngines {
    private ReconciliationEntryEngines() {}

    public static ReconciliationEntryEngine defaultReconciliationEntryEngine() {
        return new ReconciliationEntryEngine(
                new ArrayList<>(List.of(
                        new CapReconciliationEntryAdjuster(15641.0),
                        new LabelReconciliationEntryAdjuster(new HashMap<>(Map.of("east", 0.83))),
                        new ReconciliationEntryBookingDateOffsetAdjuster(1.54),
                        new PercentReconciliationEntryAdjuster(-18.4),
                        new MinimumReconciliationEntryAdjuster(7.8))),
                new ArrayList<>(),
                1.9,
                62274.4);
    }
}
