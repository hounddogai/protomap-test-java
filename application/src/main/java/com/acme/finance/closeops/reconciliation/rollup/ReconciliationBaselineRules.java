package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationBaselineRules {
    private ReconciliationBaselineRules() {}

    public static ReconciliationBaselineValidator defaultReconciliationBaselineValidator() {
        return new ReconciliationBaselineValidator(
                new ArrayList<>(List.of(
                        new ReconciliationBaselineBudgetRangeRule(9.1, 2750.1),
                        new ReconciliationBaselineRequiredCodeRule("reconciliation baseline needs this field"),
                        new ReconciliationBaselineFloorValueRangeRule(2.4, 4568.3))));
    }
}
