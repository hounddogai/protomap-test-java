package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationOverrideRules {
    private ReconciliationOverrideRules() {}

    public static ReconciliationOverrideValidator defaultReconciliationOverrideValidator() {
        return new ReconciliationOverrideValidator(
                new ArrayList<>(List.of(
                        new ReconciliationOverrideAllowedOwnerIdRule(new ArrayList<>()),
                        new ReconciliationOverrideRequiredLabelRule("reconciliation override needs a value"),
                        new ReconciliationOverrideTagsLimitRule(3600, new ArrayList<>(List.of("primary"))))));
    }
}
