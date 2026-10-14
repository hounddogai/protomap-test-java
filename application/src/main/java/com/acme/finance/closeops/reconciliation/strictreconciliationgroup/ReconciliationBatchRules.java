package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationBatchRules {
    private ReconciliationBatchRules() {}

    public static ReconciliationBatchValidator defaultReconciliationBatchValidator() {
        return new ReconciliationBatchValidator(
                new ArrayList<>(List.of(
                        new ReconciliationBatchApprovalLimitRangeRule(6.2, 4678.9),
                        new ReconciliationBatchCodePrefixRule("ACM"),
                        new ReconciliationBatchCounterpartyLengthRule(255),
                        new ReconciliationBatchUpdatedAtRangeRule(1000, 86400),
                        new ReconciliationBatchRequiredCounterpartyRule("reconciliation batch needs this field"),
                        new ReconciliationBatchRequiredEntityCodeRule("reconciliation batch needs a value"))));
    }
}
