package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ReconciliationScoreEngines {
    private ReconciliationScoreEngines() {}

    public static ReconciliationScoreEngine defaultReconciliationScoreEngine(Registry flags) {
        return new ReconciliationScoreEngine(
                new ArrayList<>(List.of(
                        new MinimumReconciliationScoreAdjuster(19.6),
                        new PercentReconciliationScoreAdjuster(16.1),
                        new CapReconciliationScoreAdjuster(13331.0),
                        new FlaggedReconciliationScoreAdjuster(flags, "reconciliation-score-capped", 7.9))),
                new ArrayList<>(),
                0.2,
                67510.7);
    }
}
