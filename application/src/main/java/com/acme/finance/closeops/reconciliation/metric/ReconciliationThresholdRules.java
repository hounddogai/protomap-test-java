package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationThresholdRules {
    private ReconciliationThresholdRules() {}

    public static ReconciliationThresholdValidator defaultReconciliationThresholdValidator() {
        return new ReconciliationThresholdValidator(
                new ArrayList<>(List.of(
                        new ReconciliationThresholdTitleLengthRule(64),
                        new ReconciliationThresholdRequiredCodeRule("reconciliation threshold needs a value"),
                        new ReconciliationThresholdCodeLengthRule(16))));
    }
}
