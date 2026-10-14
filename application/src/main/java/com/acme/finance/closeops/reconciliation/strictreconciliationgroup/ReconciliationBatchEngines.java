package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ReconciliationBatchEngines {
    private ReconciliationBatchEngines() {}

    public static ReconciliationBatchEngine defaultReconciliationBatchEngine(Registry flags) {
        return new ReconciliationBatchEngine(
                new ArrayList<>(List.of(
                        new MinimumReconciliationBatchAdjuster(35.6),
                        new TieredReconciliationBatchAdjuster(
                                new ArrayList<>(List.of(285.0, 8300.0, 8845.0)),
                                new ArrayList<>(List.of(0.98, 0.94, 0.83))),
                        new FlaggedReconciliationBatchAdjuster(flags, "reconciliation-batch-batched", -6.4))),
                new ArrayList<>(),
                1.0,
                95076.8);
    }
}
