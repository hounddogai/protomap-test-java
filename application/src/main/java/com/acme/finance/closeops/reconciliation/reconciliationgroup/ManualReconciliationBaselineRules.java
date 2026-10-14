package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public final class ManualReconciliationBaselineRules {
    private ManualReconciliationBaselineRules() {}

    public static ManualReconciliationBaselineValidator defaultManualReconciliationBaselineValidator() {
        return new ManualReconciliationBaselineValidator(
                new ArrayList<>(List.of(
                        new ManualReconciliationBaselineCodeLengthRule(32),
                        new ManualReconciliationBaselineChecksumLengthRule(3600),
                        new ManualReconciliationBaselineRequiredTitleRule("manual reconciliation baseline needs an entry"),
                        new ManualReconciliationBaselineMarginRangeRule(3.1, 920.9))));
    }
}
