package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationVarianceRules {
    private ReconciliationVarianceRules() {}

    public static ReconciliationVarianceValidator defaultReconciliationVarianceValidator() {
        return new ReconciliationVarianceValidator(
                new ArrayList<>(List.of(
                        new ReconciliationVariancePriorityRangeRule(1000, 3600),
                        new ReconciliationVarianceRequiredLabelRule("reconciliation variance needs a value"),
                        new ReconciliationVarianceAllowedCodeRule(new ArrayList<>(List.of("adaptive"))))));
    }
}
