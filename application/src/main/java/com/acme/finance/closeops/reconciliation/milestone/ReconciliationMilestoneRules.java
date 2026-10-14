package com.acme.finance.closeops.reconciliation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationMilestoneRules {
    private ReconciliationMilestoneRules() {}

    public static ReconciliationMilestoneValidator defaultReconciliationMilestoneValidator() {
        return new ReconciliationMilestoneValidator(
                new ArrayList<>(List.of(
                        new ReconciliationMilestoneSourceLengthRule(64),
                        new ReconciliationMilestoneRequiredCodeRule("reconciliation milestone needs an entry"),
                        new ReconciliationMilestoneRequiredCategoryRule("reconciliation milestone needs a value"))));
    }
}
