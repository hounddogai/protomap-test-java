package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationDraftEngines {
    private ReconciliationDraftEngines() {}

    public static ReconciliationDraftEngine defaultReconciliationDraftEngine() {
        return new ReconciliationDraftEngine(
                new ArrayList<>(List.of(
                        new MinimumReconciliationDraftAdjuster(24.9),
                        new PercentReconciliationDraftAdjuster(-0.5),
                        new LabelReconciliationDraftAdjuster(new HashMap<>(Map.of("central", 1.26, "west", 0.99))),
                        new CapReconciliationDraftAdjuster(14734.0))),
                new ArrayList<>(),
                3.2,
                15573.3);
    }
}
