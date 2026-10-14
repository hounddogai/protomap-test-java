package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationAssignmentRules {
    private ReconciliationAssignmentRules() {}

    public static ReconciliationAssignmentValidator defaultReconciliationAssignmentValidator() {
        return new ReconciliationAssignmentValidator(
                new ArrayList<>(List.of(
                        new ReconciliationAssignmentSummaryLengthRule(80),
                        new ReconciliationAssignmentCodeLengthRule(120),
                        new ReconciliationAssignmentNameLengthRule(32),
                        new ReconciliationAssignmentFxRateRangeRule(5.7, 4693.5),
                        new ReconciliationAssignmentAllowedDescriptionRule(new ArrayList<>(List.of("batched", "fallback"))))));
    }
}
