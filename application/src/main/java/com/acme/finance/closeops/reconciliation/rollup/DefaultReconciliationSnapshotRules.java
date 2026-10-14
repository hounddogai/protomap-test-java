package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.List;

public final class DefaultReconciliationSnapshotRules {
    private DefaultReconciliationSnapshotRules() {}

    public static DefaultReconciliationSnapshotValidator defaultDefaultReconciliationSnapshotValidator() {
        return new DefaultReconciliationSnapshotValidator(
                new ArrayList<>(List.of(
                        new DefaultReconciliationSnapshotCodeLengthRule(3600),
                        new DefaultReconciliationSnapshotLocaleLengthRule(64),
                        new DefaultReconciliationSnapshotTitleLengthRule(86400),
                        new DefaultReconciliationSnapshotBudgetRangeRule(5.8, 4196.7),
                        new DefaultReconciliationSnapshotAllowedCodeRule(new ArrayList<>(List.of("default", "fallback"))))));
    }
}
