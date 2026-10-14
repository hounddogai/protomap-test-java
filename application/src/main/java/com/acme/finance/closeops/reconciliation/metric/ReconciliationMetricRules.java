package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationMetricRules {
    private ReconciliationMetricRules() {}

    public static ReconciliationMetricValidator defaultReconciliationMetricValidator() {
        return new ReconciliationMetricValidator(
                new ArrayList<>(List.of(
                        new ReconciliationMetricLabelLengthRule(64),
                        new ReconciliationMetricPrincipalRangeRule(8.1, 2411.5),
                        new ReconciliationMetricAllowedCodeRule(new ArrayList<>(List.of("tiered", "adaptive"))),
                        new ReconciliationMetricCodeLengthRule(255),
                        new ReconciliationMetricRequiredLocaleRule("reconciliation metric needs this field"))));
    }
}
