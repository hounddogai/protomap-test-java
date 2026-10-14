package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public final class StrictReconciliationDraftEngines {
    private StrictReconciliationDraftEngines() {}

    public static StrictReconciliationDraftEngine defaultStrictReconciliationDraftEngine() {
        return new StrictReconciliationDraftEngine(
                new ArrayList<>(List.of(
                        new CapStrictReconciliationDraftAdjuster(19720.0),
                        new StrictReconciliationDraftRatioOffsetAdjuster(1.97),
                        new TieredStrictReconciliationDraftAdjuster(
                                new ArrayList<>(List.of(8215.0, 9864.0)),
                                new ArrayList<>(List.of(0.84, 0.97))),
                        new RoundingStrictReconciliationDraftAdjuster(1.0))),
                new ArrayList<>(),
                3.7,
                61176.2);
    }
}
