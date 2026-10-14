package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledReconciliationRequestRules {
    private ScheduledReconciliationRequestRules() {}

    public static ScheduledReconciliationRequestValidator defaultScheduledReconciliationRequestValidator() {
        return new ScheduledReconciliationRequestValidator(
                new ArrayList<>(List.of(
                        new ScheduledReconciliationRequestAllowedGlAccountRule(
                                new ArrayList<>(List.of("pending", "weighted", "global"))),
                        new ScheduledReconciliationRequestRequiredLabelRule("scheduled reconciliation request needs this field"),
                        new ScheduledReconciliationRequestBudgetRangeRule(0.0, 3230.5),
                        new ScheduledReconciliationRequestRequiredTitleRule("scheduled reconciliation request needs an entry"),
                        new ScheduledReconciliationRequestLabelLengthRule(120),
                        new ScheduledReconciliationRequestCodeLengthRule(255))));
    }
}
