package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationPlanRules {
    private ReconciliationPlanRules() {}

    public static ReconciliationPlanValidator defaultReconciliationPlanValidator() {
        return new ReconciliationPlanValidator(
                new ArrayList<>(List.of(
                        new ReconciliationPlanStartsAtRangeRule(1000, 1000),
                        new ReconciliationPlanRequiredNameRule("reconciliation plan needs a value"),
                        new ReconciliationPlanChannelLengthRule(86400),
                        new ReconciliationPlanVisibleGuardRule(9.5))));
    }
}
