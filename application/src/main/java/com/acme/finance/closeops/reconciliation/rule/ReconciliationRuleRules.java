package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationRuleRules {
    private ReconciliationRuleRules() {}

    public static ReconciliationRuleValidator defaultReconciliationRuleValidator() {
        return new ReconciliationRuleValidator(
                new ArrayList<>(List.of(
                        new ReconciliationRuleThresholdRangeRule(1.2, 3665.4),
                        new ReconciliationRuleDurationMinutesRangeRule(32, 255),
                        new ReconciliationRuleRegionLengthRule(1000))));
    }
}
