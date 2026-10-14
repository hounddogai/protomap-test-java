package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationDigestRules {
    private ReconciliationDigestRules() {}

    public static ReconciliationDigestValidator defaultReconciliationDigestValidator() {
        return new ReconciliationDigestValidator(
                new ArrayList<>(List.of(
                        new ReconciliationDigestRequiredLabelRule("reconciliation digest needs a value"),
                        new ReconciliationDigestBudgetRangeRule(0.9, 821.0),
                        new ReconciliationDigestExternalRefLengthRule(120))));
    }
}
