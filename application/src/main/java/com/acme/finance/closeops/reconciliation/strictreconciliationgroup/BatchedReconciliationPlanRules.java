package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public final class BatchedReconciliationPlanRules {
    private BatchedReconciliationPlanRules() {}

    public static BatchedReconciliationPlanValidator defaultBatchedReconciliationPlanValidator() {
        return new BatchedReconciliationPlanValidator(
                new ArrayList<>(List.of(
                        new BatchedReconciliationPlanCodeLengthRule(80),
                        new BatchedReconciliationPlanTitleLengthRule(120),
                        new BatchedReconciliationPlanSourceLengthRule(64),
                        new BatchedReconciliationPlanRequiredCategoryRule("batched reconciliation plan needs this field"),
                        new BatchedReconciliationPlanCreatedAtRangeRule(32, 255))));
    }
}
